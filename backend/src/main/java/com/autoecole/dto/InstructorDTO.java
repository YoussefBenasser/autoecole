package com.autoecole.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO for Instructor responses
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InstructorDTO {
    private Long id;
    private Long userId;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String specialization;
    private LocalDate hireDate;
    private String status;
    private String licenseNumber;
    private Integer yearsOfExperience;
    private String qualifications;
    private Double hourlyRate;
    private Integer maxStudentsPerDay;
    private LocalDateTime createdAt;
}
