package com.autoecole.service;

import com.autoecole.dto.BookingDTO;
import com.autoecole.exception.ResourceNotFoundException;
import com.autoecole.dto.BookingRequest;
import com.autoecole.entity.*;
import com.autoecole.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Booking operations
 */
@Service
@RequiredArgsConstructor
public class BookingService {

        private final BookingRepository bookingRepository;
        private final StudentRepository studentRepository;
        private final InstructorRepository instructorRepository;
        private final VehicleRepository vehicleRepository;
        private final LessonRepository lessonRepository;

        public List<BookingDTO> getAllBookings() {
                return bookingRepository.findAll().stream()
                                .map(this::convertToDTO)
                                .collect(Collectors.toList());
        }

        public BookingDTO getBookingById(Long id) {
                Booking booking = bookingRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", id));
                return convertToDTO(booking);
        }

        public List<BookingDTO> getBookingsByStudentId(Long studentId) {
                return bookingRepository.findByStudentId(studentId).stream()
                                .map(this::convertToDTO)
                                .collect(Collectors.toList());
        }

        public List<BookingDTO> getBookingsByInstructorId(Long instructorId) {
                return bookingRepository.findByInstructorId(instructorId).stream()
                                .map(this::convertToDTO)
                                .collect(Collectors.toList());
        }

        public List<BookingDTO> getUpcomingBookings() {
                return bookingRepository.findUpcomingBookings(LocalDateTime.now()).stream()
                                .map(this::convertToDTO)
                                .collect(Collectors.toList());
        }

        @Transactional
        public BookingDTO createBooking(BookingRequest request) {
                Student student = studentRepository.findById(request.getStudentId())
                                .orElseThrow(() -> new ResourceNotFoundException("Student", "id",
                                                request.getStudentId()));

                Instructor instructor = instructorRepository.findById(request.getInstructorId())
                                .orElseThrow(() -> new ResourceNotFoundException("Instructor", "id",
                                                request.getInstructorId()));

                Lesson lesson = lessonRepository.findById(request.getLessonId())
                                .orElseThrow(() -> new ResourceNotFoundException("Lesson", "id",
                                                request.getLessonId()));

                // Check for instructor conflicts
                if (bookingRepository.hasInstructorConflict(
                                request.getInstructorId(),
                                request.getScheduledStartTime(),
                                request.getScheduledEndTime())) {
                        throw new IllegalArgumentException("Instructor is not available at the requested time");
                }

                Vehicle vehicle = null;
                if (request.getVehicleId() != null) {
                        vehicle = vehicleRepository.findById(request.getVehicleId())
                                        .orElseThrow(() -> new ResourceNotFoundException("Vehicle", "id",
                                                        request.getVehicleId()));

                        // Check for vehicle conflicts
                        if (bookingRepository.hasVehicleConflict(
                                        request.getVehicleId(),
                                        request.getScheduledStartTime(),
                                        request.getScheduledEndTime())) {
                                throw new IllegalArgumentException("Vehicle is not available at the requested time");
                        }
                }

                Booking booking = Booking.builder()
                                .student(student)
                                .instructor(instructor)
                                .vehicle(vehicle)
                                .lesson(lesson)
                                .scheduledStartTime(request.getScheduledStartTime())
                                .scheduledEndTime(request.getScheduledEndTime())
                                .status(Booking.BookingStatus.SCHEDULED)
                                .notes(request.getNotes())
                                .build();

                Booking savedBooking = bookingRepository.save(booking);
                return convertToDTO(savedBooking);
        }

        @Transactional
        public BookingDTO updateBooking(Long id, BookingRequest request) {
                Booking booking = bookingRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", id));

                booking.setScheduledStartTime(request.getScheduledStartTime());
                booking.setScheduledEndTime(request.getScheduledEndTime());
                booking.setNotes(request.getNotes());

                Booking updatedBooking = bookingRepository.save(booking);
                return convertToDTO(updatedBooking);
        }

        @Transactional
        public void cancelBooking(Long id, String reason) {
                Booking booking = bookingRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", id));

                booking.setStatus(Booking.BookingStatus.CANCELLED);
                booking.setCancellationReason(reason);
                bookingRepository.save(booking);
        }

        @Transactional
        public void deleteBooking(Long id) {
                Booking booking = bookingRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", id));
                bookingRepository.delete(booking);
        }

        private BookingDTO convertToDTO(Booking booking) {
                String vehicleInfo = booking.getVehicle() != null
                                ? booking.getVehicle().getBrand() + " " + booking.getVehicle().getModel() +
                                                " (" + booking.getVehicle().getRegistrationNumber() + ")"
                                : null;

                return BookingDTO.builder()
                                .id(booking.getId())
                                .studentId(booking.getStudent().getId())
                                .studentName(booking.getStudent().getUser().getFirstName() + " " +
                                                booking.getStudent().getUser().getLastName())
                                .instructorId(booking.getInstructor().getId())
                                .instructorName(booking.getInstructor().getUser().getFirstName() + " " +
                                                booking.getInstructor().getUser().getLastName())
                                .vehicleId(booking.getVehicle() != null ? booking.getVehicle().getId() : null)
                                .vehicleInfo(vehicleInfo)
                                .lessonId(booking.getLesson().getId())
                                .lessonName(booking.getLesson().getName())
                                .lessonType(booking.getLesson().getLessonType().name())
                                .scheduledStartTime(booking.getScheduledStartTime())
                                .scheduledEndTime(booking.getScheduledEndTime())
                                .actualStartTime(booking.getActualStartTime())
                                .actualEndTime(booking.getActualEndTime())
                                .status(booking.getStatus().name())
                                .notes(booking.getNotes())
                                .cancellationReason(booking.getCancellationReason())
                                .createdAt(booking.getCreatedAt())
                                .build();
        }
}
