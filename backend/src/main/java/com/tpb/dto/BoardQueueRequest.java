package com.tpb.dto;

public class BoardQueueRequest {
    private Long rideId;
    private Integer limit;

    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }

    public Integer getLimit() { return limit; }
    public void setLimit(Integer limit) { this.limit = limit; }
}
