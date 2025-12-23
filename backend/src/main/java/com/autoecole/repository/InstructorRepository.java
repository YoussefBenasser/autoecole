package com.autoecole.repository;

import com.autoecole.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Instructor entity
 */
@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {

    /**
     * Find instructor by user ID
     */
    Optional<Instructor> findByUserId(Long userId);

    /**
     * Find instructors by status
     */
    List<Instructor> findByStatus(Instructor.InstructorStatus status);

    /**
     * Find instructors by specialization
     */
    List<Instructor> findBySpecializationContainingIgnoreCase(String specialization);

    /**
     * Search instructors by name
     */
    @Query("SELECT i FROM Instructor i WHERE " +
            "LOWER(i.user.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(i.user.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(i.user.username) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Instructor> searchByName(@Param("searchTerm") String searchTerm);

    /**
     * Count instructors by status
     */
    Long countByStatus(Instructor.InstructorStatus status);
}
