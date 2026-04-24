package com.tpb.controller;

import com.tpb.dto.JoinQueueRequest;
import com.tpb.entity.RideQueue;
import com.tpb.service.RideQueueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/queue")
@CrossOrigin(origins = "*") // Allows calls from frontend
public class QueueController {

    private final RideQueueService queueService;

    public QueueController(RideQueueService queueService) {
        this.queueService = queueService;
    }

    @PostMapping("/join")
    public ResponseEntity<?> joinQueue(@Valid @RequestBody JoinQueueRequest request) {
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        RideQueue response = queueService.joinQueue(email, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(com.tpb.dto.QueueResponse.from(response, "Joined queue successfully"));
    }

    @GetMapping("/{rideId}")
    public ResponseEntity<List<com.tpb.dto.QueueResponse>> getFullQueueList(@PathVariable Long rideId) {
        List<RideQueue> queue = queueService.getQueueForRide(rideId);
        List<com.tpb.dto.QueueResponse> responses = queue.stream()
            .map(q -> com.tpb.dto.QueueResponse.from(q, "Queue Position"))
            .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PostMapping("/board")
    public ResponseEntity<?> boardQueue(@Valid @RequestBody com.tpb.dto.BoardQueueRequest request) {
        List<RideQueue> boardedUsers = queueService.boardUsers(request);
        List<com.tpb.dto.QueueResponse> responses = boardedUsers.stream()
            .map(q -> com.tpb.dto.QueueResponse.from(q, "Boarded!"))
            .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/position")
    public ResponseEntity<?> getUserPosition(@RequestParam Long userId, @RequestParam Long rideId) {
        com.tpb.dto.PositionResponse response = queueService.getUserPosition(userId, rideId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my")
    public ResponseEntity<?> getMyQueues(@RequestParam Long userId) {
        return ResponseEntity.ok(queueService.getMyQueues(userId));
    }

    @PostMapping("/leave")
    public ResponseEntity<?> leaveQueue(@Valid @RequestBody JoinQueueRequest request) {
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        RideQueue leftQueue = queueService.leaveQueue(email, request);
        return ResponseEntity.ok(com.tpb.dto.QueueResponse.from(leftQueue, "Left queue successfully"));
    }
}
