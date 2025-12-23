package com.autoecole.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO for Vehicle responses
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleDTO {
    private Long id;
    private String registrationNumber;
    private String brand;
    private String model;
    private Integer yearOfManufacture;
    private String type;
    private String status;
    private String color;
    private String transmissionType;
    private String fuelType;
    private Integer currentMileage;
    private LocalDate lastMaintenanceDate;
    private LocalDate nextMaintenanceDate;
    private LocalDate insuranceExpiry;
    private String notes;
    private LocalDateTime createdAt;
}
