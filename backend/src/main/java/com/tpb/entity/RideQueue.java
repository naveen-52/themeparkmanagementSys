package com.tpb.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "ride_queue", uniqueConstraints = {
    @jakarta.persistence.UniqueConstraint(columnNames = {"rideId", "position", "status"})
})
public class RideQueue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "user_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private User user;

    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "ride_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private Ride ride;

    @Column(nullable = false)
    private Integer position;

    @Column(nullable = false)
    private String status; // WAITING, BOARDED

    public RideQueue() {}

    public RideQueue(Long userId, Long rideId, Integer position, String status) {
        User u = new User();
        u.setId(userId);
        this.user = u;
        Ride r = new Ride();
        r.setId(rideId);
        this.ride = r;
        this.position = position;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return user != null ? user.getId() : null; }
    public void setUserId(Long userId) { 
        if (this.user == null) this.user = new User();
        this.user.setId(userId); 
    }

    public Long getRideId() { return ride != null ? ride.getId() : null; }
    public void setRideId(Long rideId) { 
        if (this.ride == null) this.ride = new Ride();
        this.ride.setId(rideId); 
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Ride getRide() { return ride; }
    public void setRide(Ride ride) { this.ride = ride; }

    public Integer getPosition() { return position; }
    public void setPosition(Integer position) { this.position = position; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
