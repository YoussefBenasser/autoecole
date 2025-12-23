package com.autoecole.repository;

import com.autoecole.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Vehicle entity
 */
@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    /**
     * Find vehicle by registration number
     */
    Optional<Vehicle> findByRegistrationNumber(String registrationNumber);

    /**
     * Find vehicles by status
     */
    List<Vehicle> findByStatus(Vehicle.VehicleStatus status);

    /**
     * Find vehicles by type
     */
    List<Vehicle> findByType(Vehicle.VehicleType type);

    /**
     * Find vehicles needing maintenance
     */
    List<Vehicle> findByNextMaintenanceDateBefore(LocalDate date);

    /**
     * Find vehicles with expiring insurance
     */
    List<Vehicle> findByInsuranceExpiryBefore(LocalDate date);

    /**
     * Count vehicles by status
     */
    Long countByStatus(Vehicle.VehicleStatus status);
}
