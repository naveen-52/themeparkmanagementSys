package com.tpb.service;

import com.tpb.dto.JoinQueueRequest;
import com.tpb.entity.RideQueue;
import com.tpb.entity.Ticket;
import com.tpb.repository.RideQueueRepository;
import com.tpb.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;
import com.tpb.repository.UserRepository;
import com.tpb.repository.RideRepository;
import org.springframework.dao.DataIntegrityViolationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class RideQueueService {

    private static final Logger log = LoggerFactory.getLogger(RideQueueService.class);

    private final RideQueueRepository rideQueueRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final RideRepository rideRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public RideQueueService(RideQueueRepository rideQueueRepository, 
                            TicketRepository ticketRepository,
                            UserRepository userRepository,
                            RideRepository rideRepository,
                            SimpMessagingTemplate messagingTemplate) {
        this.rideQueueRepository = rideQueueRepository;
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.rideRepository = rideRepository;
        this.messagingTemplate = messagingTemplate;
    }

    private void broadcastQueueSync(Long rideId) {
        // Broadcast the real-time updated waiting list to anyone subscribed to this ride's topic
        List<RideQueue> fullQueue = getQueueForRide(rideId);
        messagingTemplate.convertAndSend("/topic/queue/" + rideId, fullQueue);
    }

    @Transactional
    public RideQueue joinQueue(String email, JoinQueueRequest request) {
        com.tpb.entity.User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Long userId = user.getId();

        // Validation ensuring IDs exist & globally locks the User boundary against phantom DB races
        java.util.Optional<com.tpb.entity.User> lockedUser = userRepository.findByIdForUpdate(userId);
        if (lockedUser.isEmpty()) {
            throw new IllegalArgumentException("User ID does not exist.");
        }
        if (!rideRepository.existsById(request.getRideId())) {
            throw new IllegalArgumentException("Ride ID does not exist.");
        }
        
        // 1. Check if user has a VALID USED ticket (entered park) AND it is actively valid TODAY
        List<Ticket> usedTickets = ticketRepository.findByUser_IdAndStatus(userId, "USED");
        boolean hasValidTodayTicket = usedTickets.stream()
                .anyMatch(t -> t.getValidDate().equals(java.time.LocalDate.now()));

        if (!hasValidTodayTicket) {
            throw new IllegalArgumentException("User has not entered the park today! Valid USED ticket for today required.");
        }

        // 2. Prevent duplicate queue entry globally (one ride allowed at a time)
        boolean alreadyWaiting = rideQueueRepository.existsByUser_IdAndStatus(userId, "WAITING");
        if (alreadyWaiting) {
            throw new IllegalArgumentException("You are already waiting in a queue! Finish or leave your current ride first.");
        }

        int maxRetries = 3;
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                // 3. Assign position (last + 1)
                int newPosition = 1; // Default if queue is currently empty
                var lastInLine = rideQueueRepository.findTopByRide_IdAndStatusOrderByPositionDesc(request.getRideId(), "WAITING");
                if (lastInLine.isPresent()) {
                    newPosition = lastInLine.get().getPosition() + 1;
                }

                // 4. Save and return safely to database natively executing the unique constraints
                RideQueue queueRecord = new RideQueue(
                    userId,
                    request.getRideId(),
                    newPosition,
                    "WAITING"
                );
                
                RideQueue saved = rideQueueRepository.saveAndFlush(queueRecord);
                
                // Broadcast WebSocket update after saving
                broadcastQueueSync(request.getRideId());
                
                log.info("User ID {} successfully joined queue for Ride ID {} at position {}", userId, request.getRideId(), newPosition);
                return saved;
                
            } catch (DataIntegrityViolationException ex) {
                if (attempt == maxRetries) {
                    log.error("Failed to safely insert user into queue after {} attempts due to collision constraint", maxRetries);
                    throw new RuntimeException("System is busy assigning queue positions, please try again.");
                }
                log.warn("Queue position collision detected internally, re-estimating position (Attempt {}/{})", attempt + 1, maxRetries);
            }
        }
        return null;
    }

    public List<RideQueue> getQueueForRide(Long rideId) {
        // Return full queue list ordered by position
        return rideQueueRepository.findByRide_IdAndStatusOrderByPositionAsc(rideId, "WAITING");
    }

    @Transactional
    public List<RideQueue> boardUsers(com.tpb.dto.BoardQueueRequest request) {
        log.info("Attempting to board {} users from Ride ID {}", request.getLimit(), request.getRideId());
        
        if (request.getLimit() == null || request.getLimit() <= 0) {
            log.warn("Invalid boarding limit provided for Ride ID {}", request.getRideId());
            throw new IllegalArgumentException("Boarding limit must be a positive number.");
        }
        
        // 1. Fetch exactly ONLY the users we are going to board, strictly locking them natively against concurrent access
        List<RideQueue> toBoard = rideQueueRepository.findBoardingBatchWithLock(
            request.getRideId(), "WAITING", org.springframework.data.domain.PageRequest.of(0, request.getLimit())
        );
        
        if (toBoard.isEmpty()) {
            throw new IllegalArgumentException("No users waiting in queue for this ride.");
        }
        
        int highestPositionBoarded = toBoard.get(toBoard.size() - 1).getPosition();
        
        // 2. Update status strictly to these models
        for (RideQueue queueRecord : toBoard) {
            queueRecord.setStatus("BOARDED");
            queueRecord.setPosition(-queueRecord.getId().intValue());
        }
        
        // Save the boarded users
        rideQueueRepository.saveAllAndFlush(toBoard);
        
        // 3. Delegate shifting entirely natively to the DB natively
        rideQueueRepository.decrementPositions(request.getRideId(), toBoard.size(), highestPositionBoarded);

        // Broadcast WebSocket update after boarding
        broadcastQueueSync(request.getRideId());
        
        log.info("Successfully boarded {} users on Ride ID {}", toBoard.size(), request.getRideId());
        return toBoard;
    }

    public com.tpb.dto.PositionResponse getUserPosition(Long userId, Long rideId) {
        java.util.Optional<RideQueue> userRecord = rideQueueRepository.findByUser_IdAndRide_IdAndStatus(userId, rideId, "WAITING");
        
        if (userRecord.isEmpty()) {
            throw new IllegalArgumentException("User is not currently waiting for this ride.");
        }

        int position = userRecord.get().getPosition();
        // Assume fixed 3 minutes wait time per preceding position
        int estimatedWaitTimeMinutes = position * 3;

        return new com.tpb.dto.PositionResponse(position, estimatedWaitTimeMinutes);
    }

    public List<java.util.Map<String, Object>> getMyQueues(Long userId) {
        List<RideQueue> queues = rideQueueRepository.findByUser_IdAndStatus(userId, "WAITING");
        return queues.stream().map(q -> {
            int position = q.getPosition();
            return java.util.Map.of(
                "rideId", (Object) q.getRideId(),
                "position", (Object) position,
                "estimatedWaitTimeMinutes", (Object) (position * 3),
                "status", (Object) q.getStatus()
            );
        }).collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public RideQueue leaveQueue(String email, JoinQueueRequest request) {
        com.tpb.entity.User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Long userId = user.getId();

        java.util.Optional<RideQueue> userRecord = rideQueueRepository.findByUser_IdAndRide_IdAndStatus(userId, request.getRideId(), "WAITING");
        
        if (userRecord.isEmpty()) {
            throw new IllegalArgumentException("User is not currently waiting for this ride.");
        }

        RideQueue qRecord = userRecord.get();
        int cancelledPosition = qRecord.getPosition();
        qRecord.setStatus("CANCELLED");
        qRecord.setPosition(-qRecord.getId().intValue());
        
        RideQueue saved = rideQueueRepository.saveAndFlush(qRecord);
        
        // Recalculate natively without massive memory drain
        rideQueueRepository.decrementPositions(request.getRideId(), 1, cancelledPosition);
        
        broadcastQueueSync(request.getRideId());
        
        log.info("User ID {} left the queue for Ride ID {}", userId, request.getRideId());
        return saved;
    }
}
