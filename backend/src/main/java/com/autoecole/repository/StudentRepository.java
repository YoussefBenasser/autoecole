package com.autoecole.repository;

import com.autoecole.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Student entity
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Find student by user ID
     */
    Optional<Student> findByUserId(Long userId);

    /**
     * Find students by status
     */
    List<Student> findByStatus(Student.StudentStatus status);

    /**
     * Find students by license type
     */
    List<Student> findByLicenseType(String licenseType);

    /**
     * Search students by name
     */
    @Query("SELECT s FROM Student s WHERE " +
            "LOWER(s.user.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(s.user.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(s.user.username) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Student> searchByName(@Param("searchTerm") String searchTerm);

    /**
     * Count students by status
     */
    Long countByStatus(Student.StudentStatus status);
}
