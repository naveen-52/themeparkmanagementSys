package com.tpb.service;

import com.tpb.dto.MaintenanceRequest;
import com.tpb.entity.MaintenanceLog;
import com.tpb.entity.Ride;
import com.tpb.repository.MaintenanceRepository;
import com.tpb.repository.RideRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final RideRepository rideRepository;

    public MaintenanceService(MaintenanceRepository maintenanceRepository, RideRepository rideRepository) {
        this.maintenanceRepository = maintenanceRepository;
        this.rideRepository = rideRepository;
    }

    public MaintenanceLog reportIssue(MaintenanceRequest request) {
        Ride ride = rideRepository.findById(request.getRideId())
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));

        String reporter = SecurityContextHolder.getContext().getAuthentication().getName();
        MaintenanceLog log = new MaintenanceLog(ride, request.getIssueType(), request.getDescription(), reporter);

        // Auto-set ride to MAINTENANCE status
        ride.setStatus("MAINTENANCE");
        rideRepository.save(ride);

        return maintenanceRepository.save(log);
    }

    public MaintenanceLog updateStatus(Long id, String status) {
        MaintenanceLog log = maintenanceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Maintenance log not found"));
        log.setStatus(status);

        // If resolved, restore ride to OPERATIONAL
        if ("RESOLVED".equals(status)) {
            log.getRide().setStatus("OPERATIONAL");
            rideRepository.save(log.getRide());
        }

        return maintenanceRepository.save(log);
    }

    public List<MaintenanceLog> getAllLogs() {
        return maintenanceRepository.findAllByOrderByReportedAtDesc();
    }

    public List<MaintenanceLog> getLogsByRide(Long rideId) {
        return maintenanceRepository.findByRide_IdOrderByReportedAtDesc(rideId);
    }
}
