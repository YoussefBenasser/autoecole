package com.autoecole.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Lesson entity representing lesson types and templates
 */
@Entity
@Table(name = "lessons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "lesson_type", nullable = false, length = 20)
    private LessonType lessonType;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Integer duration; // Duration in minutes

    @Column(nullable = false)
    private Double price;

    @Column(name = "requires_vehicle")
    @Builder.Default
    private Boolean requiresVehicle = false;

    /**
     * Lesson type enum
     */
    public enum LessonType {
        THEORY,
        PRACTICAL_DRIVING,
        SIMULATION,
        EXAM_PREPARATION
    }
}
