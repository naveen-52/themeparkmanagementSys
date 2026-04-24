package com.tpb.repository;

import com.tpb.entity.RideQueue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;

@Repository
public interface RideQueueRepository extends JpaRepository<RideQueue, Long> {
    
    // Checks if user is already waiting unconditionally for a ride
    boolean existsByUser_IdAndRide_IdAndStatus(Long userId, Long rideId, String status);

    // Checks if the user is waiting anywhere at all in the park
    boolean existsByUser_IdAndStatus(Long userId, String status);

    // Get the complete queue list for a ride
    List<RideQueue> findByRide_IdAndStatusOrderByPositionAsc(Long rideId, String status);

    // Get paginated/limited active queue to prevent loading 1000s into memory
    List<RideQueue> findByRide_IdAndStatusOrderByPositionAsc(Long rideId, String status, org.springframework.data.domain.Pageable pageable);

    // Lock specifically selected rows natively for safe boarding extraction
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM RideQueue r WHERE r.ride.id = :rideId AND r.status = :status ORDER BY r.position ASC")
    List<RideQueue> findBoardingBatchWithLock(@Param("rideId") Long rideId, @Param("status") String status, org.springframework.data.domain.Pageable pageable);

    // Get highest position assigned in the specific ride queue
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<RideQueue> findTopByRide_IdAndStatusOrderByPositionDesc(Long rideId, String status);

    // Find specific user's queue entry
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<RideQueue> findByUser_IdAndRide_IdAndStatus(Long userId, Long rideId, String status);

    // List all queues for a user by status
    List<RideQueue> findByUser_IdAndStatus(Long userId, String status);

    @Modifying
    @Query("UPDATE RideQueue r SET r.position = r.position - :shiftAmount WHERE r.ride.id = :rideId AND r.status = 'WAITING' AND r.position > :thresholdPosition")
    int decrementPositions(@Param("rideId") Long rideId, @Param("shiftAmount") int shiftAmount, @Param("thresholdPosition") int thresholdPosition);
}
