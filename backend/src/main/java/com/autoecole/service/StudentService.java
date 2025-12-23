package com.autoecole.service;

import com.autoecole.dto.StudentDTO;
import com.autoecole.exception.ResourceNotFoundException;
import com.autoecole.dto.StudentRequest;
import com.autoecole.entity.Student;
import com.autoecole.entity.User;
import com.autoecole.repository.StudentRepository;
import com.autoecole.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Student operations
 */
@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;

    /**
     * Get all students
     */
    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get student by ID
     */
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        return convertToDTO(student);
    }

    /**
     * Get student by user ID
     */
    public StudentDTO getStudentByUserId(Long userId) {
        Student student = studentRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "userId", userId));
        return convertToDTO(student);
    }

    /**
     * Create new student
     */
    @Transactional
    public StudentDTO createStudent(StudentRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", request.getUserId()));

        // Check if student profile already exists for this user
        if (studentRepository.findByUserId(user.getId()).isPresent()) {
            throw new IllegalArgumentException("Student profile already exists for this user");
        }

        Student student = Student.builder()
                .user(user)
                .licenseType(request.getLicenseType())
                .registrationDate(
                        request.getRegistrationDate() != null ? request.getRegistrationDate() : LocalDate.now())
                .status(Student.StudentStatus.ACTIVE)
                .dateOfBirth(request.getDateOfBirth())
                .address(request.getAddress())
                .emergencyContact(request.getEmergencyContact())
                .emergencyPhone(request.getEmergencyPhone())
                .theoryHoursCompleted(0)
                .drivingHoursCompleted(0)
                .theoryExamPassed(false)
                .drivingExamPassed(false)
                .build();

        Student savedStudent = studentRepository.save(student);
        return convertToDTO(savedStudent);
    }

    /**
     * Update student
     */
    @Transactional
    public StudentDTO updateStudent(Long id, StudentRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));

        student.setLicenseType(request.getLicenseType());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setAddress(request.getAddress());
        student.setEmergencyContact(request.getEmergencyContact());
        student.setEmergencyPhone(request.getEmergencyPhone());

        Student updatedStudent = studentRepository.save(student);
        return convertToDTO(updatedStudent);
    }

    /**
     * Delete student
     */
    @Transactional
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        studentRepository.delete(student);
    }

    /**
     * Search students by name
     */
    public List<StudentDTO> searchStudents(String searchTerm) {
        return studentRepository.searchByName(searchTerm).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get students by status
     */
    public List<StudentDTO> getStudentsByStatus(String status) {
        Student.StudentStatus studentStatus = Student.StudentStatus.valueOf(status.toUpperCase());
        return studentRepository.findByStatus(studentStatus).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Convert Student entity to DTO
     */
    private StudentDTO convertToDTO(Student student) {
        return StudentDTO.builder()
                .id(student.getId())
                .userId(student.getUser().getId())
                .username(student.getUser().getUsername())
                .firstName(student.getUser().getFirstName())
                .lastName(student.getUser().getLastName())
                .email(student.getUser().getEmail())
                .phone(student.getUser().getPhone())
                .licenseType(student.getLicenseType())
                .registrationDate(student.getRegistrationDate())
                .status(student.getStatus().name())
                .dateOfBirth(student.getDateOfBirth())
                .address(student.getAddress())
                .emergencyContact(student.getEmergencyContact())
                .emergencyPhone(student.getEmergencyPhone())
                .theoryHoursCompleted(student.getTheoryHoursCompleted())
                .drivingHoursCompleted(student.getDrivingHoursCompleted())
                .theoryExamPassed(student.getTheoryExamPassed())
                .drivingExamPassed(student.getDrivingExamPassed())
                .createdAt(student.getCreatedAt())
                .build();
    }
}
