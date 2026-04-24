package com.tpb.dto;

import com.tpb.entity.Ride;

import java.time.LocalDateTime;

/**
 * Read-only response DTO for a {@link Ride}.
 * Built via the static {@link #from(Ride)} factory.
 */
public class RideResponse {

    private Long          id;
    private String        name;
    private String        description;
    private Integer       capacity;
    private Integer       durationMinutes;
    private Integer       minHeightCm;
    private String        status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // ── Static factory ───────────────────────────────────────

    public static RideResponse from(Ride ride) {
        RideResponse dto      = new RideResponse();
        dto.id                = ride.getId();
        dto.name              = ride.getName();
        dto.description       = ride.getDescription();
        dto.capacity          = ride.getCapacity();
        dto.durationMinutes   = ride.getDurationMinutes();
        dto.minHeightCm       = ride.getMinHeightCm();
        dto.status            = ride.getStatus();
        dto.createdAt         = ride.getCreatedAt();
        dto.updatedAt         = ride.getUpdatedAt();
        return dto;
    }

    // ── Getters ──────────────────────────────────────────────

    public Long          getId()              { return id; }
    public String        getName()            { return name; }
    public String        getDescription()     { return description; }
    public Integer       getCapacity()        { return capacity; }
    public Integer       getDurationMinutes() { return durationMinutes; }
    public Integer       getMinHeightCm()     { return minHeightCm; }
    public String        getStatus()          { return status; }
    public LocalDateTime getCreatedAt()       { return createdAt; }
    public LocalDateTime getUpdatedAt()       { return updatedAt; }
}
