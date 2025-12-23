package com.autoecole.repository;

import com.autoecole.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for Booking entity
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    /**
     * Find bookings by student ID
     */
    List<Booking> findByStudentId(Long studentId);

    /**
     * Find bookings by instructor ID
     */
    List<Booking> findByInstructorId(Long instructorId);

    /**
     * Find bookings by vehicle ID
     */
    List<Booking> findByVehicleId(Long vehicleId);

    /**
     * Find bookings by status
     */
    List<Booking> findByStatus(Booking.BookingStatus status);

    /**
     * Find bookings for a student within a date range
     */
    @Query("SELECT b FROM Booking b WHERE b.student.id = :studentId " +
            "AND b.scheduledStartTime >= :startDate " +
            "AND b.scheduledEndTime <= :endDate " +
            "ORDER BY b.scheduledStartTime")
    List<Booking> findByStudentIdAndDateRange(
            @Param("studentId") Long studentId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);

    /**
     * Find bookings for an instructor within a date range
     */
    @Query("SELECT b FROM Booking b WHERE b.instructor.id = :instructorId " +
            "AND b.scheduledStartTime >= :startDate " +
            "AND b.scheduledEndTime <= :endDate " +
            "ORDER BY b.scheduledStartTime")
    List<Booking> findByInstructorIdAndDateRange(
            @Param("instructorId") Long instructorId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);

    /**
     * Check for scheduling conflicts for instructor
     */
    @Query("SELECT COUNT(b) > 0 FROM Booking b WHERE b.instructor.id = :instructorId " +
            "AND b.status NOT IN ('CANCELLED', 'COMPLETED') " +
            "AND ((b.scheduledStartTime <= :endTime AND b.scheduledEndTime >= :startTime))")
    Boolean hasInstructorConflict(
            @Param("instructorId") Long instructorId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);

    /**
     * Check for scheduling conflicts for vehicle
     */
    @Query("SELECT COUNT(b) > 0 FROM Booking b WHERE b.vehicle.id = :vehicleId " +
            "AND b.status NOT IN ('CANCELLED', 'COMPLETED') " +
            "AND ((b.scheduledStartTime <= :endTime AND b.scheduledEndTime >= :startTime))")
    Boolean hasVehicleConflict(
            @Param("vehicleId") Long vehicleId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);

    /**
     * Find upcoming bookings
     */
    @Query("SELECT b FROM Booking b WHERE b.scheduledStartTime >= :now " +
            "AND b.status IN ('SCHEDULED', 'CONFIRMED') " +
            "ORDER BY b.scheduledStartTime")
    List<Booking> findUpcomingBookings(@Param("now") LocalDateTime now);

    /**
     * Count bookings by status
     */
    Long countByStatus(Booking.BookingStatus status);
}
