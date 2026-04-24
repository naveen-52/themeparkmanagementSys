package com.tpb.dto;

import java.time.LocalDate;

public class TicketRequest {
    private LocalDate validDate;

    public LocalDate getValidDate() {
        return validDate;
    }
    public void setValidDate(LocalDate validDate) {
        this.validDate = validDate;
    }
}
