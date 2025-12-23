package com.autoecole.repository;

import com.autoecole.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Lesson entity
 */
@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {

    /**
     * Find lessons by type
     */
    List<Lesson> findByLessonType(Lesson.LessonType lessonType);

    /**
     * Find lessons that require a vehicle
     */
    List<Lesson> findByRequiresVehicle(Boolean requiresVehicle);
}
