package com.autoecole.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Progress entity for tracking student progress and evaluations
 */
@Entity
@Table(name = "progress")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instructor_id", nullable = false)
    private Instructor instructor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_id", nullable = false)
    private Lesson lesson;

    @Column(name = "completion_date", nullable = false)
    private LocalDate completionDate;

    @Column(nullable = false)
    private Integer score; // Score out of 100

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PerformanceLevel performanceLevel;

    @Column(name = "instructor_notes", length = 1000)
    private String instructorNotes;

    @Column(name = "areas_of_improvement", length = 500)
    private String areasOfImprovement;

    @Column(name = "strengths", length = 500)
    private String strengths;

    @Column(name = "hours_logged")
    private Double hoursLogged;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Performance level enum
     */
    public enum PerformanceLevel {
        EXCELLENT,
        GOOD,
        SATISFACTORY,
        NEEDS_IMPROVEMENT,
        POOR
    }
}
