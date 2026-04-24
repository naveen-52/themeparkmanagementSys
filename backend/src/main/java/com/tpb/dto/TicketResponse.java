package com.tpb.dto;

import com.tpb.entity.Ticket;
import java.time.LocalDate;

public class TicketResponse {
    private String ticketCode;
    private Long userId;
    private String status;
    private LocalDate validDate;
    private String message;

    public TicketResponse(Ticket ticket, String message) {
        this.ticketCode = ticket.getTicketCode();
        this.userId = ticket.getUserId();
        this.status = ticket.getStatus();
        this.validDate = ticket.getValidDate();
        this.message = message;
    }

    public TicketResponse(String message) {
        this.message = message;
    }

    public String getTicketCode() { return ticketCode; }
    public Long getUserId() { return userId; }
    public String getStatus() { return status; }
    public LocalDate getValidDate() { return validDate; }
    public String getMessage() { return message; }
}
