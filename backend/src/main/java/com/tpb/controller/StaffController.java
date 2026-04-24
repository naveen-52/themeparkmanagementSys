package com.tpb.controller;

import com.tpb.dto.BoardRequest;
import com.tpb.dto.QueueResponse;
import com.tpb.dto.TicketResponse;
import com.tpb.service.RideQueueService;
import com.tpb.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Dedicated controller for Staff Operations.
 * Aggregates common entrance validations and ride boarding operations.
 *
 * <pre>
 *   GET   /api/staff/validate-ticket/{code}  – check entry ticket status
 *   PATCH /api/staff/use-ticket/{code}       – redeem ticket at park entrance
 *   POST  /api/staff/board                  – staff boards user onto a ride
 * </pre>
 */
@RestController
@RequestMapping("/api/staff")
@CrossOrigin(origins = "*")
public class StaffController {

    private final TicketService ticketService;
    private final RideQueueService queueService;

    public StaffController(TicketService ticketService, RideQueueService queueService) {
        this.ticketService = ticketService;
        this.queueService = queueService;
    }

    // ── Ticket Validation (Park Entrance) ─────────────────────

    /**
     * Validates a ticket code (Read-Only). Used by staff scanner.
     */
    @GetMapping("/validate-ticket/{code}")
    public ResponseEntity<TicketResponse> validateTicket(@PathVariable String code) {
        return ResponseEntity.ok(ticketService.validateTicket(new com.tpb.dto.ValidateTicketRequest(code)));
    }

    // ── Mark as Used (Park Entrance) ──────────────────────────

    /**
     * Marks a ticket as USED when they physically enter the park.
     */
    @PatchMapping("/use-ticket/{code}")
    public ResponseEntity<TicketResponse> useTicket(@PathVariable String code) {
        return ResponseEntity.ok(ticketService.useTicket(new com.tpb.dto.ValidateTicketRequest(code)));
    }

    // ── Ride Boarding (Ride Entrance) ─────────────────────────

    /**
     * Boards a user onto a ride using their ticket.
     * Valdates ride status and ticket day-validity.
     */
    @PostMapping("/board")
    public ResponseEntity<QueueResponse> boardUser(@Valid @RequestBody BoardRequest request) {
        com.tpb.dto.BoardQueueRequest boardReq = new com.tpb.dto.BoardQueueRequest();
        boardReq.setRideId(request.getRideId());
        boardReq.setLimit(1);
        
        java.util.List<com.tpb.entity.RideQueue> boarded = queueService.boardUsers(boardReq);
        if (boarded.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(QueueResponse.from(boarded.get(0), "Boarded successfully!"));
    }

    // ── Global Error Handler ──────────────────────────────────

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }
}
