package com.autoecole.repository;

import com.autoecole.entity.Progress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Progress entity
 */
@Repository
public interface ProgressRepository extends JpaRepository<Progress, Long> {

    /**
     * Find progress records by student ID
     */
    List<Progress> findByStudentIdOrderByCompletionDateDesc(Long studentId);

    /**
     * Find progress records by instructor ID
     */
    List<Progress> findByInstructorIdOrderByCompletionDateDesc(Long instructorId);

    /**
     * Find progress records by performance level
     */
    List<Progress> findByPerformanceLevel(Progress.PerformanceLevel performanceLevel);

    /**
     * Calculate average score for a student
     */
    @Query("SELECT AVG(p.score) FROM Progress p WHERE p.student.id = :studentId")
    Double calculateAverageScore(@Param("studentId") Long studentId);

    /**
     * Get total hours logged by student
     */
    @Query("SELECT SUM(p.hoursLogged) FROM Progress p WHERE p.student.id = :studentId")
    Double getTotalHoursLogged(@Param("studentId") Long studentId);

    /**
     * Find recent progress for a student
     */
    @Query("SELECT p FROM Progress p WHERE p.student.id = :studentId " +
            "ORDER BY p.completionDate DESC")
    List<Progress> findRecentProgressByStudentId(@Param("studentId") Long studentId);
}
