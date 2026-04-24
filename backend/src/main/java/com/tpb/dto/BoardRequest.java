package com.tpb.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Payload for POST /api/staff/board.
 * Represents a staff member validating a ticket at a ride to let the user on.
 */
public class BoardRequest {

    @NotBlank(message = "Ticket code is required")
    private String ticketCode;

    @NotNull(message = "Ride ID is required")
    private Long rideId;

    public String getTicketCode() { return ticketCode; }
    public void setTicketCode(String ticketCode) { this.ticketCode = ticketCode; }

    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }
}
