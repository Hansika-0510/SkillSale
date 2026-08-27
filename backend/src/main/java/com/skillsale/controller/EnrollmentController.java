package com.skillsale.controller;

import com.skillsale.dto.enrollment.EnrollmentDTO;
import com.skillsale.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/users/{userId}/courses/{courseId}/enroll")
    public ResponseEntity<EnrollmentDTO> enrollUser(
            @PathVariable Long userId,
            @PathVariable Long courseId) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(enrollmentService.enrollUser(userId, courseId));
    }

    @GetMapping("/users/{userId}/enrollments")
    public ResponseEntity<List<EnrollmentDTO>> getUserEnrollments(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                enrollmentService.getEnrollmentsByUser(userId)
        );
    }

    @GetMapping("/courses/{courseId}/enrollments")
    public ResponseEntity<List<EnrollmentDTO>> getCourseEnrollments(
            @PathVariable Long courseId) {

        return ResponseEntity.ok(
                enrollmentService.getEnrollmentsByCourse(courseId)
        );
    }

    @PatchMapping("/enrollments/{enrollmentId}/progress")
    public ResponseEntity<EnrollmentDTO> updateProgress(
            @PathVariable Long enrollmentId,
            @RequestParam Integer progress) {

        return ResponseEntity.ok(
                enrollmentService.updateProgress(enrollmentId, progress)
        );
    }
}