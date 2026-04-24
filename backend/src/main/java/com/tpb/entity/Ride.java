package com.tpb.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Represents a theme park ride.
 *
 * <h3>Status lifecycle</h3>
 * <pre>
 *   OPERATIONAL  ←→  MAINTENANCE   (staff toggles)
 *   OPERATIONAL  →   CLOSED        (end of day / admin action)
 *   CLOSED       →   OPERATIONAL
 * </pre>
 */
@Entity
@Table(name = "rides")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Display name shown to guests, e.g. "Thunder Mountain" */
    @Column(nullable = false, length = 100)
    private String name;

    /** Short description shown on the park map. */
    @Column(length = 500)
    private String description;

    /** Maximum number of riders per cycle. */
    @Column(nullable = false)
    private Integer capacity;

    /** Approximate ride duration in minutes. */
    @Column(nullable = false)
    private Integer durationMinutes;

    /** Minimum height requirement in centimetres (0 = no restriction). */
    @Column(nullable = false)
    private Integer minHeightCm;

    /**
     * One of: OPERATIONAL, MAINTENANCE, CLOSED
     * Kept as a plain String for simplicity (no enum file needed).
     */
    @Column(nullable = false, length = 20)
    private String status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // ── Status constants ──────────────────────────────────────

    public static final class RideStatus {
        public static final String OPERATIONAL = "OPERATIONAL";
        public static final String MAINTENANCE = "MAINTENANCE";
        public static final String CLOSED      = "CLOSED";
        private RideStatus() {}
    }

    // ── Constructors ─────────────────────────────────────────

    public Ride() {}

    public Ride(String name, String description,
                Integer capacity, Integer durationMinutes,
                Integer minHeightCm) {
        this.name            = name;
        this.description     = description;
        this.capacity        = capacity;
        this.durationMinutes = durationMinutes;
        this.minHeightCm     = minHeightCm;
        this.status          = RideStatus.OPERATIONAL;
        this.createdAt       = LocalDateTime.now();
        this.updatedAt       = LocalDateTime.now();
    }

    // ── Getters & Setters ────────────────────────────────────

    public Long    getId()                              { return id; }
    public void    setId(Long id)                       { this.id = id; }

    public String  getName()                            { return name; }
    public void    setName(String name)                 { this.name = name; }

    public String  getDescription()                     { return description; }
    public void    setDescription(String d)             { this.description = d; }

    public Integer getCapacity()                        { return capacity; }
    public void    setCapacity(Integer c)               { this.capacity = c; }

    public Integer getDurationMinutes()                 { return durationMinutes; }
    public void    setDurationMinutes(Integer d)        { this.durationMinutes = d; }

    public Integer getMinHeightCm()                     { return minHeightCm; }
    public void    setMinHeightCm(Integer h)            { this.minHeightCm = h; }

    public String  getStatus()                          { return status; }
    public void    setStatus(String status) {
        this.status    = status;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt()                 { return createdAt; }
    public void          setCreatedAt(LocalDateTime t)  { this.createdAt = t; }

    public LocalDateTime getUpdatedAt()                 { return updatedAt; }
    public void          setUpdatedAt(LocalDateTime t)  { this.updatedAt = t; }
}
