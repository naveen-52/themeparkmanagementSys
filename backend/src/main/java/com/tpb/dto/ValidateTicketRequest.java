package com.tpb.dto;

public class ValidateTicketRequest {
    private String ticketCode;

    public ValidateTicketRequest() {}

    public ValidateTicketRequest(String ticketCode) {
        this.ticketCode = ticketCode;
    }

    public String getTicketCode() {
        return ticketCode;
    }

    public void setTicketCode(String ticketCode) {
        this.ticketCode = ticketCode;
    }
}
