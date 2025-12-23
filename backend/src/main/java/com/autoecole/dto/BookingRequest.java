package com.autoecole.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for creating/updating bookings
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Instructor ID is required")
    private Long instructorId;

    private Long vehicleId; // Optional for theory lessons

    @NotNull(message = "Lesson ID is required")
    private Long lessonId;

    @NotNull(message = "Scheduled start time is required")
    private LocalDateTime scheduledStartTime;

    @NotNull(message = "Scheduled end time is required")
    private LocalDateTime scheduledEndTime;

    private String notes;
}
