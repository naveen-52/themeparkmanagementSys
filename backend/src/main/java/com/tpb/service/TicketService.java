package com.tpb.service;

import com.tpb.dto.TicketRequest;
import com.tpb.dto.TicketResponse;
import com.tpb.entity.Ticket;
import com.tpb.repository.TicketRepository;
import com.tpb.repository.UserRepository;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import org.springframework.dao.DataIntegrityViolationException;

@Service
public class TicketService {

    private static final Logger log = LoggerFactory.getLogger(TicketService.class);

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    
    private static final String CHARSET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    public TicketService(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    public TicketResponse buyTicket(String email, TicketRequest request) {
        com.tpb.entity.User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Long userId = user.getId();

        log.info("Processing ticket purchase for User ID {}", userId);

        int maxRetries = 3;
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            String uniqueCode = generateUniqueCode();
            Ticket newTicket = new Ticket(
                uniqueCode,
                userId,
                "ACTIVE", // Default status
                request.getValidDate()
            );

            try {
                Ticket savedTicket = ticketRepository.saveAndFlush(newTicket);
                log.info("Successfully generated ticket {} for User ID {}", uniqueCode, userId);
                return new TicketResponse(savedTicket, "Ticket purchased successfully!");
            } catch (DataIntegrityViolationException e) {
                if (attempt == maxRetries) {
                    log.error("Failed to generate unique ticket randomly after {} attempts", maxRetries);
                    throw new RuntimeException("System busy protecting collision, please try again.");
                }
                log.warn("Duplicate ticket randomly generated, retrying (Attempt {}/{})", attempt + 1, maxRetries);
            }
        }
        return null; // Should never theoretically be reached outside exceptions
    }

    private String generateUniqueCode() {
        String code;
        do {
            StringBuilder sb = new StringBuilder("TPB-");
            for (int i = 0; i < 5; i++) {
                sb.append(CHARSET.charAt(RANDOM.nextInt(CHARSET.length())));
            }
            code = sb.toString();
        } while (ticketRepository.existsByTicketCode(code)); // loop guard against extremely rare collision
        return code;
    }

    @Transactional
    public TicketResponse validateTicket(com.tpb.dto.ValidateTicketRequest request) {
        log.info("Attempting to validate ticket code: {}", request.getTicketCode());
        
        java.util.Optional<Ticket> ticketOpt = ticketRepository.findByTicketCodeForUpdate(request.getTicketCode());
        if (ticketOpt.isEmpty()) {
            log.warn("Validation failed: Ticket {} not found", request.getTicketCode());
            throw new IllegalArgumentException("Ticket not found!");
        }

        Ticket ticket = ticketOpt.get();

        if (!"ACTIVE".equals(ticket.getStatus())) {
            throw new IllegalArgumentException("Ticket is " + ticket.getStatus() + " and cannot be used!");
        }

        if (!ticket.getValidDate().equals(java.time.LocalDate.now())) {
            throw new IllegalArgumentException("Ticket is only valid on " + ticket.getValidDate() + "!");
        }

        log.info("Successfully validated ticket {} for User ID {}", ticket.getTicketCode(), ticket.getUserId());
        return new TicketResponse(ticket, "Ticket successfully validated.");
    }

    @Transactional
    public TicketResponse useTicket(com.tpb.dto.ValidateTicketRequest request) {
        log.info("Attempting to consume ticket code: {}", request.getTicketCode());
        
        java.util.Optional<Ticket> ticketOpt = ticketRepository.findByTicketCodeForUpdate(request.getTicketCode());
        if (ticketOpt.isEmpty()) {
            log.warn("Consumption failed: Ticket {} not found", request.getTicketCode());
            throw new IllegalArgumentException("Ticket not found!");
        }

        Ticket ticket = ticketOpt.get();

        if (!"ACTIVE".equals(ticket.getStatus())) {
            throw new IllegalArgumentException("Ticket is " + ticket.getStatus() + " and cannot be used!");
        }

        if (!ticket.getValidDate().equals(java.time.LocalDate.now())) {
            throw new IllegalArgumentException("Ticket is only valid on " + ticket.getValidDate() + "!");
        }

        // 4. Mark ticket as USED and return
        ticket.setStatus("USED");
        ticketRepository.save(ticket);

        log.info("Successfully consumed ticket {} for User ID {}", ticket.getTicketCode(), ticket.getUserId());
        return new TicketResponse(ticket, "Ticket successfully validated and consumed.");
    }

    public java.util.List<TicketResponse> getMyActiveTickets(Long userId) {
        return ticketRepository.findByUser_IdAndStatus(userId, "ACTIVE")
                .stream()
                .map(t -> new TicketResponse(t, "Active Ticket"))
                .collect(java.util.stream.Collectors.toList());
    }
}
