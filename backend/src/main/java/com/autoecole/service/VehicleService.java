package com.autoecole.service;

import com.autoecole.dto.VehicleDTO;
import com.autoecole.exception.ResourceNotFoundException;
import com.autoecole.dto.VehicleRequest;
import com.autoecole.entity.Vehicle;
import com.autoecole.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Vehicle operations
 */
@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public List<VehicleDTO> getAllVehicles() {
        return vehicleRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public VehicleDTO getVehicleById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle", "id", id));
        return convertToDTO(vehicle);
    }

    public List<VehicleDTO> getVehiclesByStatus(String status) {
        Vehicle.VehicleStatus vehicleStatus = Vehicle.VehicleStatus.valueOf(status.toUpperCase());
        return vehicleRepository.findByStatus(vehicleStatus).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public VehicleDTO createVehicle(VehicleRequest request) {
        if (vehicleRepository.findByRegistrationNumber(request.getRegistrationNumber()).isPresent()) {
            throw new IllegalArgumentException("Vehicle with this registration number already exists");
        }

        Vehicle vehicle = Vehicle.builder()
                .registrationNumber(request.getRegistrationNumber())
                .brand(request.getBrand())
                .model(request.getModel())
                .yearOfManufacture(request.getYearOfManufacture())
                .type(Vehicle.VehicleType.valueOf(request.getType().toUpperCase()))
                .status(Vehicle.VehicleStatus.AVAILABLE)
                .color(request.getColor())
                .transmissionType(request.getTransmissionType())
                .fuelType(request.getFuelType())
                .currentMileage(request.getCurrentMileage())
                .lastMaintenanceDate(request.getLastMaintenanceDate())
                .nextMaintenanceDate(request.getNextMaintenanceDate())
                .insuranceExpiry(request.getInsuranceExpiry())
                .notes(request.getNotes())
                .build();

        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return convertToDTO(savedVehicle);
    }

    @Transactional
    public VehicleDTO updateVehicle(Long id, VehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle", "id", id));

        vehicle.setBrand(request.getBrand());
        vehicle.setModel(request.getModel());
        vehicle.setYearOfManufacture(request.getYearOfManufacture());
        vehicle.setColor(request.getColor());
        vehicle.setTransmissionType(request.getTransmissionType());
        vehicle.setFuelType(request.getFuelType());
        vehicle.setCurrentMileage(request.getCurrentMileage());
        vehicle.setLastMaintenanceDate(request.getLastMaintenanceDate());
        vehicle.setNextMaintenanceDate(request.getNextMaintenanceDate());
        vehicle.setInsuranceExpiry(request.getInsuranceExpiry());
        vehicle.setNotes(request.getNotes());

        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        return convertToDTO(updatedVehicle);
    }

    @Transactional
    public void deleteVehicle(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle", "id", id));
        vehicleRepository.delete(vehicle);
    }

    private VehicleDTO convertToDTO(Vehicle vehicle) {
        return VehicleDTO.builder()
                .id(vehicle.getId())
                .registrationNumber(vehicle.getRegistrationNumber())
                .brand(vehicle.getBrand())
                .model(vehicle.getModel())
                .yearOfManufacture(vehicle.getYearOfManufacture())
                .type(vehicle.getType().name())
                .status(vehicle.getStatus().name())
                .color(vehicle.getColor())
                .transmissionType(vehicle.getTransmissionType())
                .fuelType(vehicle.getFuelType())
                .currentMileage(vehicle.getCurrentMileage())
                .lastMaintenanceDate(vehicle.getLastMaintenanceDate())
                .nextMaintenanceDate(vehicle.getNextMaintenanceDate())
                .insuranceExpiry(vehicle.getInsuranceExpiry())
                .notes(vehicle.getNotes())
                .createdAt(vehicle.getCreatedAt())
                .build();
    }
}
