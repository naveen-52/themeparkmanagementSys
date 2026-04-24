package com.tpb.dto;

import com.tpb.entity.RideQueue;

/**
 * Read-only response DTO for RideQueue records (Boarding / Queueing).
 */
public class QueueResponse {

    private Long id;
    private Long rideId;
    private Long userId;
    private Integer position;
    private String status;
    private String message; // Optional informational message

    public static QueueResponse from(RideQueue queue) {
        return from(queue, null);
    }

    public static QueueResponse from(RideQueue queue, String message) {
        QueueResponse dto = new QueueResponse();
        dto.id = queue.getId();
        dto.rideId = queue.getRide() != null ? queue.getRide().getId() : null;
        dto.userId = queue.getUser() != null ? queue.getUser().getId() : null;
        dto.position = queue.getPosition();
        dto.status = queue.getStatus();
        dto.message = message;
        return dto;
    }

    // ── Getters ──────────────────────────────────────────────

    public Long getId() { return id; }
    public Long getRideId() { return rideId; }
    public Long getUserId() { return userId; }
    public Integer getPosition() { return position; }
    public String getStatus() { return status; }
    public String getMessage() { return message; }
}
