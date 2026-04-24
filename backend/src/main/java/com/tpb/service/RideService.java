package com.tpb.service;

import com.tpb.dto.RideRequest;
import com.tpb.dto.RideResponse;
import com.tpb.entity.Ride;
import com.tpb.entity.Ride.RideStatus;
import com.tpb.repository.RideRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Business logic for the Ride module.
 *
 * <h3>Operations</h3>
 * <ul>
 *   <li>{@link #createRide}          – add a new ride (admin)</li>
 *   <li>{@link #getAllRides}          – list every ride</li>
 *   <li>{@link #getRideById}          – fetch one ride by id</li>
 *   <li>{@link #getRidesByStatus}     – filter by OPERATIONAL / MAINTENANCE / CLOSED</li>
 *   <li>{@link #updateRide}           – edit ride details (admin)</li>
 *   <li>{@link #updateStatus}         – change ride status (staff / admin)</li>
 *   <li>{@link #deleteRide}           – remove a ride (admin)</li>
 * </ul>
 */
@Service
public class RideService {

    /** Valid status values accepted by {@link #updateStatus}. */
    private static final Set<String> VALID_STATUSES = Set.of(
            RideStatus.OPERATIONAL,
            RideStatus.MAINTENANCE,
            RideStatus.CLOSED
    );

    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    // ── CREATE ────────────────────────────────────────────────

    /**
     * Adds a new ride.  Ride names must be unique (case-insensitive).
     *
     * @throws IllegalArgumentException if a ride with the same name already exists
     */
    @Transactional
    public RideResponse createRide(RideRequest request) {

        if (rideRepository.existsByNameIgnoreCase(request.getName())) {
            throw new IllegalArgumentException(
                    "A ride named '" + request.getName() + "' already exists");
        }

        Ride ride = new Ride(
                request.getName(),
                request.getDescription(),
                request.getCapacity(),
                request.getDurationMinutes(),
                request.getMinHeightCm()
        );

        return RideResponse.from(rideRepository.save(ride));
    }

    // ── READ – all ────────────────────────────────────────────

    /**
     * Returns every ride regardless of status.
     */
    @Transactional(readOnly = true)
    public List<RideResponse> getAllRides() {
        return rideRepository.findAll()
                .stream()
                .map(RideResponse::from)
                .collect(Collectors.toList());
    }

    // ── READ – by id ──────────────────────────────────────────

    /**
     * Returns one ride by its primary key.
     *
     * @throws IllegalArgumentException if the id is not found
     */
    @Transactional(readOnly = true)
    public RideResponse getRideById(Long id) {
        Ride ride = findOrThrow(id);
        return RideResponse.from(ride);
    }

    // ── READ – by status ──────────────────────────────────────

    /**
     * Returns rides filtered by status string.
     *
     * @param status one of OPERATIONAL, MAINTENANCE, CLOSED
     * @throws IllegalArgumentException for unrecognised status values
     */
    @Transactional(readOnly = true)
    public List<RideResponse> getRidesByStatus(String status) {
        String upper = status.toUpperCase();
        if (!VALID_STATUSES.contains(upper)) {
            throw new IllegalArgumentException(
                    "Invalid status '" + status + "'. Valid values: " + VALID_STATUSES);
        }
        return rideRepository.findByStatus(upper)
                .stream()
                .map(RideResponse::from)
                .collect(Collectors.toList());
    }

    // ── UPDATE – details ──────────────────────────────────────

    /**
     * Replaces all editable fields of a ride.
     * The ride status is NOT changed by this method; use {@link #updateStatus} instead.
     *
     * @throws IllegalArgumentException if the id is not found, or the new name
     *                                  is already taken by a different ride
     */
    @Transactional
    public RideResponse updateRide(Long id, RideRequest request) {

        Ride ride = findOrThrow(id);

        // Name uniqueness check – only enforce if the name is actually changing
        boolean nameChanged = !ride.getName().equalsIgnoreCase(request.getName());
        if (nameChanged && rideRepository.existsByNameIgnoreCase(request.getName())) {
            throw new IllegalArgumentException(
                    "A ride named '" + request.getName() + "' already exists");
        }

        ride.setName(request.getName());
        ride.setDescription(request.getDescription());
        ride.setCapacity(request.getCapacity());
        ride.setDurationMinutes(request.getDurationMinutes());
        ride.setMinHeightCm(request.getMinHeightCm());
        // updatedAt is set automatically inside setStatus / or explicitly here:
        ride.setUpdatedAt(java.time.LocalDateTime.now());

        return RideResponse.from(rideRepository.save(ride));
    }

    // ── UPDATE – status only ──────────────────────────────────

    /**
     * Changes the operational status of a ride.
     *
     * @param id     the ride's primary key
     * @param status target status: OPERATIONAL | MAINTENANCE | CLOSED
     * @throws IllegalArgumentException if the id is not found or status is invalid
     */
    @Transactional
    public RideResponse updateStatus(Long id, String status) {

        String upper = status.toUpperCase();
        if (!VALID_STATUSES.contains(upper)) {
            throw new IllegalArgumentException(
                    "Invalid status '" + status + "'. Valid values: " + VALID_STATUSES);
        }

        Ride ride = findOrThrow(id);
        ride.setStatus(upper);          // setStatus also updates updatedAt
        return RideResponse.from(rideRepository.save(ride));
    }

    // ── DELETE ────────────────────────────────────────────────

    /**
     * Permanently removes a ride from the database.
     *
     * @throws IllegalArgumentException if the id is not found
     */
    @Transactional
    public void deleteRide(Long id) {
        Ride ride = findOrThrow(id);
        rideRepository.delete(ride);
    }

    // ── INTERNAL HELPERS ──────────────────────────────────────

    private Ride findOrThrow(Long id) {
        return rideRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Ride not found with id: " + id));
    }
}
