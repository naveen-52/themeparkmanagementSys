package com.tpb.controller;

import com.tpb.dto.RideRequest;
import com.tpb.dto.RideResponse;
import com.tpb.service.RideService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST controller for the Ride module.
 *
 * <pre>
 *   POST    /api/rides                      – create a new ride
 *   GET     /api/rides                      – list all rides
 *   GET     /api/rides/{id}                 – get one ride by id
 *   GET     /api/rides/status/{status}      – filter by OPERATIONAL|MAINTENANCE|CLOSED
 *   PUT     /api/rides/{id}                 – update ride details
 *   PATCH   /api/rides/{id}/status          – change ride status only
 *   DELETE  /api/rides/{id}                 – remove a ride
 * </pre>
 */
@RestController
@RequestMapping("/api/rides")
@CrossOrigin(origins = "*")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    // ── POST /api/rides ───────────────────────────────────────

    /**
     * Creates a new ride.
     * HTTP 201 Created on success.
     * HTTP 400 if validation fails or name is already taken.
     */
    @PostMapping
    public ResponseEntity<RideResponse> createRide(
            @Valid @RequestBody RideRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(rideService.createRide(request));
    }

    // ── GET /api/rides ────────────────────────────────────────

    /**
     * Returns all rides (no filter).
     * HTTP 200 with list (may be empty).
     */
    @GetMapping
    public ResponseEntity<List<RideResponse>> getAllRides() {
        return ResponseEntity.ok(rideService.getAllRides());
    }

    // ── GET /api/rides/{id} ───────────────────────────────────

    /**
     * Returns a single ride by primary-key id.
     * HTTP 200 on success, 400 if not found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RideResponse> getRideById(@PathVariable Long id) {
        return ResponseEntity.ok(rideService.getRideById(id));
    }

    // ── GET /api/rides/status/{status} ────────────────────────

    /**
     * Returns rides filtered by a specific status.
     * HTTP 200 with list (may be empty).
     * HTTP 400 if status string is not recognised.
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<RideResponse>> getRidesByStatus(
            @PathVariable String status) {

        return ResponseEntity.ok(rideService.getRidesByStatus(status));
    }

    // ── PUT /api/rides/{id} ───────────────────────────────────

    /**
     * Replaces all editable details of a ride.
     * Does NOT change status (use PATCH /status for that).
     * HTTP 200 on success, 400 if not found or duplicate name.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RideResponse> updateRide(
            @PathVariable Long id,
            @Valid @RequestBody RideRequest request) {

        return ResponseEntity.ok(rideService.updateRide(id, request));
    }

    // ── PATCH /api/rides/{id}/status ─────────────────────────

    /**
     * Changes the operational status of a ride.
     * Body: { "status": "MAINTENANCE" }
     * HTTP 200 on success, 400 if id not found or status invalid.
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<RideResponse> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        String status = body.get("status");
        if (status == null || status.isBlank()) {
            return ResponseEntity
                    .badRequest()
                    .body(null);  // ExceptionHandler will format it below
        }
        return ResponseEntity.ok(rideService.updateStatus(id, status));
    }

    // ── DELETE /api/rides/{id} ────────────────────────────────

    /**
     * Permanently deletes a ride.
     * HTTP 204 No Content on success.
     * HTTP 400 if not found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRide(@PathVariable Long id) {
        rideService.deleteRide(id);
        return ResponseEntity.noContent().build();
    }

    // ── Error handler ─────────────────────────────────────────

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(
            IllegalArgumentException ex) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }
}
