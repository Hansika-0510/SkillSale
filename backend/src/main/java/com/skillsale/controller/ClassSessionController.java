package com.skillsale.controller;

import com.skillsale.dto.classsession.ClassSessionDTO;
import com.skillsale.service.ClassSessionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ClassSessionController {

    private final ClassSessionService classSessionService;

    public ClassSessionController(ClassSessionService classSessionService) {
        this.classSessionService = classSessionService;
    }

    @PostMapping("/courses/{courseId}/sessions")
    public ResponseEntity<ClassSessionDTO> createSession(
            @PathVariable Long courseId,
            @Valid @RequestBody ClassSessionDTO request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(classSessionService.createSession(courseId, request));
    }

    @GetMapping("/courses/{courseId}/sessions")
    public ResponseEntity<List<ClassSessionDTO>> getSessionsByCourse(
            @PathVariable Long courseId) {

        return ResponseEntity.ok(
                classSessionService.getSessionsByCourse(courseId)
        );
    }

    @GetMapping("/sessions/{id}")
    public ResponseEntity<ClassSessionDTO> getSessionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                classSessionService.getSessionById(id)
        );
    }

    @PutMapping("/sessions/{id}")
    public ResponseEntity<ClassSessionDTO> updateSession(
            @PathVariable Long id,
            @Valid @RequestBody ClassSessionDTO request) {

        return ResponseEntity.ok(
                classSessionService.updateSession(id, request)
        );
    }

    @DeleteMapping("/sessions/{id}")
    public ResponseEntity<Void> deleteSession(
            @PathVariable Long id) {

        classSessionService.deleteSession(id);
        return ResponseEntity.noContent().build();
    }
}