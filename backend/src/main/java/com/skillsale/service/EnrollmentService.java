package com.skillsale.service;

import com.skillsale.dto.enrollment.EnrollmentDTO;
import com.skillsale.entity.Course;
import com.skillsale.entity.Enrollment;
import com.skillsale.entity.User;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.CourseRepository;
import com.skillsale.repository.EnrollmentRepository;
import com.skillsale.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             UserRepository userRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public EnrollmentDTO enrollUser(Long userId, Long courseId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Course not found with id: " + courseId));

        if (enrollmentRepository.existsByUserAndCourse(user, course)) {
            throw new InvalidDataException(
                    "User is already enrolled in this course.");
        }

        Enrollment enrollment = new Enrollment(user, course);

        return mapToDTO(enrollmentRepository.save(enrollment));
    }

    public List<EnrollmentDTO> getEnrollmentsByUser(Long userId) {

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException(
                    "User not found with id: " + userId);
        }

        return enrollmentRepository.findByUserId(userId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public List<EnrollmentDTO> getEnrollmentsByCourse(Long courseId) {

        if (!courseRepository.existsById(courseId)) {
            throw new ResourceNotFoundException(
                    "Course not found with id: " + courseId);
        }

        return enrollmentRepository.findByCourseId(courseId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Transactional
    public EnrollmentDTO updateProgress(Long enrollmentId, Integer progress) {

        if (progress == null || progress < 0 || progress > 100) {
            throw new InvalidDataException(
                    "Progress must be between 0 and 100.");
        }

        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Enrollment not found with id: " + enrollmentId));

        enrollment.setProgress(progress);

        return mapToDTO(enrollmentRepository.save(enrollment));
    }

    private EnrollmentDTO mapToDTO(Enrollment enrollment) {

        return new EnrollmentDTO(
                enrollment.getId(),
                enrollment.getUser() != null
                        ? enrollment.getUser().getId()
                        : null,
                enrollment.getCourse() != null
                        ? enrollment.getCourse().getId()
                        : null,
                enrollment.getCourse() != null
                        ? enrollment.getCourse().getTitle()
                        : null,
                enrollment.getEnrolledAt(),
                enrollment.getProgress()
        );
    }
}