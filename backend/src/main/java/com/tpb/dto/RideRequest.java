package com.tpb.dto;

import jakarta.validation.constraints.*;

/**
 * Payload for POST /api/rides  (create a new ride).
 *
 * Example JSON:
 * {
 *   "name":            "Thunder Mountain",
 *   "description":     "A wild roller coaster through the mountains.",
 *   "capacity":        24,
 *   "durationMinutes": 3,
 *   "minHeightCm":     120
 * }
 */
public class RideRequest {

    @NotBlank(message = "name is required")
    @Size(max = 100, message = "name must be 100 characters or fewer")
    private String name;

    @Size(max = 500, message = "description must be 500 characters or fewer")
    private String description;         // optional

    @NotNull(message = "capacity is required")
    @Min(value = 1, message = "capacity must be at least 1")
    @Max(value = 500, message = "capacity must not exceed 500")
    private Integer capacity;

    @NotNull(message = "durationMinutes is required")
    @Min(value = 1, message = "durationMinutes must be at least 1")
    private Integer durationMinutes;

    @NotNull(message = "minHeightCm is required")
    @Min(value = 0, message = "minHeightCm cannot be negative")
    private Integer minHeightCm;        // 0 = no restriction

    // ── Getters & Setters ────────────────────────────────────

    public String  getName()                        { return name; }
    public void    setName(String name)             { this.name = name; }

    public String  getDescription()                 { return description; }
    public void    setDescription(String d)         { this.description = d; }

    public Integer getCapacity()                    { return capacity; }
    public void    setCapacity(Integer c)           { this.capacity = c; }

    public Integer getDurationMinutes()             { return durationMinutes; }
    public void    setDurationMinutes(Integer d)    { this.durationMinutes = d; }

    public Integer getMinHeightCm()                 { return minHeightCm; }
    public void    setMinHeightCm(Integer h)        { this.minHeightCm = h; }
}
