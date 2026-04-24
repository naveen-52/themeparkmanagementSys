package com.tpb.service;

import com.tpb.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ReportService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final RideRepository rideRepository;
    private final RideQueueRepository rideQueueRepository;
    private final MaintenanceRepository maintenanceRepository;

    public ReportService(TicketRepository ticketRepository,
                         UserRepository userRepository,
                         RideRepository rideRepository,
                         RideQueueRepository rideQueueRepository,
                         MaintenanceRepository maintenanceRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.rideRepository = rideRepository;
        this.rideQueueRepository = rideQueueRepository;
        this.maintenanceRepository = maintenanceRepository;
    }

    public Map<String, Object> getSystemReport() {
        Map<String, Object> report = new LinkedHashMap<>();

        long totalUsers = userRepository.count();
        long totalTickets = ticketRepository.count();
        long activeTickets = ticketRepository.findAll().stream()
                .filter(t -> "ACTIVE".equals(t.getStatus())).count();
        long usedTickets = ticketRepository.findAll().stream()
                .filter(t -> "USED".equals(t.getStatus())).count();
        long totalRides = rideRepository.count();
        long operationalRides = rideRepository.findAll().stream()
                .filter(r -> "OPERATIONAL".equals(r.getStatus())).count();
        long maintenanceRides = rideRepository.findAll().stream()
                .filter(r -> "MAINTENANCE".equals(r.getStatus())).count();
        long totalQueueEntries = rideQueueRepository.count();
        long boardedCount = rideQueueRepository.findAll().stream()
                .filter(q -> "BOARDED".equals(q.getStatus())).count();
        long openIssues = maintenanceRepository.findAll().stream()
                .filter(m -> !"RESOLVED".equals(m.getStatus())).count();

        // Visitor report
        Map<String, Object> visitors = new LinkedHashMap<>();
        visitors.put("total", totalUsers);
        report.put("visitors", visitors);

        // Ticket report
        Map<String, Object> tickets = new LinkedHashMap<>();
        tickets.put("total", totalTickets);
        tickets.put("active", activeTickets);
        tickets.put("used", usedTickets);
        report.put("tickets", tickets);

        // Ride report
        Map<String, Object> rides = new LinkedHashMap<>();
        rides.put("total", totalRides);
        rides.put("operational", operationalRides);
        rides.put("onMaintenance", maintenanceRides);
        report.put("rides", rides);

        // Queue/boarding report
        Map<String, Object> queue = new LinkedHashMap<>();
        queue.put("totalEntries", totalQueueEntries);
        queue.put("boarded", boardedCount);
        report.put("queue", queue);

        // Maintenance report
        Map<String, Object> maintenance = new LinkedHashMap<>();
        maintenance.put("openIssues", openIssues);
        maintenance.put("totalLogs", maintenanceRepository.count());
        report.put("maintenance", maintenance);

        return report;
    }
}
