package com.tpb.dto;

public class PositionResponse {
    private Integer position;
    private Integer estimatedWaitTimeMinutes;

    public PositionResponse(Integer position, Integer estimatedWaitTimeMinutes) {
        this.position = position;
        this.estimatedWaitTimeMinutes = estimatedWaitTimeMinutes;
    }

    public Integer getPosition() { return position; }
    public void setPosition(Integer position) { this.position = position; }

    public Integer getEstimatedWaitTimeMinutes() { return estimatedWaitTimeMinutes; }
    public void setEstimatedWaitTimeMinutes(Integer estimatedWaitTimeMinutes) { this.estimatedWaitTimeMinutes = estimatedWaitTimeMinutes; }
}
