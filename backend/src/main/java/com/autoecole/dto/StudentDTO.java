package com.autoecole.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO for Student responses
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDTO {
    private Long id;
    private Long userId;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String licenseType;
    private LocalDate registrationDate;
    private String status;
    private LocalDate dateOfBirth;
    private String address;
    private String emergencyContact;
    private String emergencyPhone;
    private Integer theoryHoursCompleted;
    private Integer drivingHoursCompleted;
    private Boolean theoryExamPassed;
    private Boolean drivingExamPassed;
    private LocalDateTime createdAt;
}
