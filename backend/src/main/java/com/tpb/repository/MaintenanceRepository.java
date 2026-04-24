package com.tpb.repository;

import com.tpb.entity.MaintenanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaintenanceRepository extends JpaRepository<MaintenanceLog, Long> {
    List<MaintenanceLog> findByRide_IdOrderByReportedAtDesc(Long rideId);
    List<MaintenanceLog> findByStatusOrderByReportedAtDesc(String status);
    List<MaintenanceLog> findAllByOrderByReportedAtDesc();
}
