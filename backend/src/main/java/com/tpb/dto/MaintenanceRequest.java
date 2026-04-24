package com.tpb.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MaintenanceRequest {

    @NotNull(message = "Ride ID is required")
    private Long rideId;

    @NotBlank(message = "Issue type is required")
    private String issueType;

    @NotBlank(message = "Description is required")
    private String description;

    public MaintenanceRequest() {}

    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }
    public String getIssueType() { return issueType; }
    public void setIssueType(String issueType) { this.issueType = issueType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
