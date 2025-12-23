package com.autoecole.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO for creating/updating instructors
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InstructorRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    private String specialization;
    private LocalDate hireDate;
    private String licenseNumber;
    private Integer yearsOfExperience;
    private String qualifications;
    private Double hourlyRate;
    private Integer maxStudentsPerDay;
}
