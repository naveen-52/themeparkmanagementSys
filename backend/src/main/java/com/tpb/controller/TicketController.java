package com.tpb.controller;

import com.tpb.dto.TicketRequest;
import com.tpb.dto.TicketResponse;
import com.tpb.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "*") // Allows calls from frontend
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/buy")
    public ResponseEntity<TicketResponse> buyTicket(@Valid @RequestBody TicketRequest request) {
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        TicketResponse response = ticketService.buyTicket(email, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/validate")
    public ResponseEntity<TicketResponse> validateTicket(@Valid @RequestBody com.tpb.dto.ValidateTicketRequest request) {
        TicketResponse response = ticketService.validateTicket(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/use")
    public ResponseEntity<TicketResponse> useTicket(@Valid @RequestBody com.tpb.dto.ValidateTicketRequest request) {
        TicketResponse response = ticketService.useTicket(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my")
    public ResponseEntity<java.util.List<TicketResponse>> getMyTickets(@RequestParam Long userId) {
        return ResponseEntity.ok(ticketService.getMyActiveTickets(userId));
    }
}
