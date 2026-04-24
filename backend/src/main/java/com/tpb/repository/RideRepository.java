package com.tpb.repository;

import com.tpb.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data-access layer for {@link Ride}.
 * Spring Data auto-implements all methods from their names.
 */
@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {

    /**
     * Returns all rides with the given status (case-sensitive).
     * Example: findByStatus("OPERATIONAL")
     */
    List<Ride> findByStatus(String status);

    /**
     * Case-insensitive name search — useful for admin lookup.
     */
    List<Ride> findByNameContainingIgnoreCase(String name);

    /**
     * Existence check before creating a ride with the same name.
     */
    boolean existsByNameIgnoreCase(String name);
}
