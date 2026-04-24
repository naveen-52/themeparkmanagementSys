package com.tpb.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "maintenance_logs")
public class MaintenanceLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ride_id", nullable = false)
    private Ride ride;

    @Column(nullable = false, length = 50)
    private String issueType; // MECHANICAL, ELECTRICAL, SAFETY, ROUTINE

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false, length = 20)
    private String status; // REPORTED, IN_PROGRESS, RESOLVED

    @Column(length = 200)
    private String reportedBy;

    @Column(nullable = false, updatable = false)
    private LocalDateTime reportedAt;

    private LocalDateTime resolvedAt;

    public MaintenanceLog() {}

    public MaintenanceLog(Ride ride, String issueType, String description, String reportedBy) {
        this.ride = ride;
        this.issueType = issueType;
        this.description = description;
        this.reportedBy = reportedBy;
        this.status = "REPORTED";
        this.reportedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Ride getRide() { return ride; }
    public void setRide(Ride ride) { this.ride = ride; }
    public String getIssueType() { return issueType; }
    public void setIssueType(String issueType) { this.issueType = issueType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) {
        this.status = status;
        if ("RESOLVED".equals(status)) this.resolvedAt = LocalDateTime.now();
    }
    public String getReportedBy() { return reportedBy; }
    public void setReportedBy(String reportedBy) { this.reportedBy = reportedBy; }
    public LocalDateTime getReportedAt() { return reportedAt; }
    public LocalDateTime getResolvedAt() { return resolvedAt; }
}
