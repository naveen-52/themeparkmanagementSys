package com.tpb.controller;

import com.tpb.dto.MaintenanceRequest;
import com.tpb.entity.MaintenanceLog;
import com.tpb.service.MaintenanceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @PostMapping("/report")
    public ResponseEntity<MaintenanceLog> reportIssue(@Valid @RequestBody MaintenanceRequest request) {
        return ResponseEntity.ok(maintenanceService.reportIssue(request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<MaintenanceLog> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(maintenanceService.updateStatus(id, body.get("status")));
    }

    @GetMapping
    public ResponseEntity<List<MaintenanceLog>> getAllLogs() {
        return ResponseEntity.ok(maintenanceService.getAllLogs());
    }

    @GetMapping("/ride/{rideId}")
    public ResponseEntity<List<MaintenanceLog>> getLogsByRide(@PathVariable Long rideId) {
        return ResponseEntity.ok(maintenanceService.getLogsByRide(rideId));
    }
}
