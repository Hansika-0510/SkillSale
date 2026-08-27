package com.skillsale.service;

import com.skillsale.dto.classsession.ClassSessionDTO;
import com.skillsale.entity.ClassSession;
import com.skillsale.entity.Course;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.ClassSessionRepository;
import com.skillsale.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClassSessionService {

    private final ClassSessionRepository classSessionRepository;
    private final CourseRepository courseRepository;

    public ClassSessionService(ClassSessionRepository classSessionRepository,
                               CourseRepository courseRepository) {
        this.classSessionRepository = classSessionRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public ClassSessionDTO createSession(Long courseId, ClassSessionDTO request) {

        if (request == null) {
            throw new InvalidDataException("Class session data cannot be null.");
        }

        if (request.getStartTime() == null || request.getEndTime() == null) {
            throw new InvalidDataException(
                    "Start time and end time are required.");
        }

        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new InvalidDataException(
                    "End time must be after start time.");
        }

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Course not found with id: " + courseId));

        ClassSession session = new ClassSession(
                course,
                request.getTitle(),
                request.getDescription(),
                request.getStartTime(),
                request.getEndTime(),
                request.getMeetingUrl()
        );

        return mapToDTO(classSessionRepository.save(session));
    }

    public List<ClassSessionDTO> getSessionsByCourse(Long courseId) {

        if (!courseRepository.existsById(courseId)) {
            throw new ResourceNotFoundException(
                    "Course not found with id: " + courseId);
        }

        return classSessionRepository
                .findByCourseIdOrderByStartTime(courseId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public ClassSessionDTO getSessionById(Long id) {

        ClassSession session = classSessionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Class session not found with id: " + id));

        return mapToDTO(session);
    }

    @Transactional
    public ClassSessionDTO updateSession(Long id, ClassSessionDTO request) {

        ClassSession session = classSessionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Class session not found with id: " + id));

        if (request.getStartTime() == null || request.getEndTime() == null) {
            throw new InvalidDataException(
                    "Start time and end time are required.");
        }

        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new InvalidDataException(
                    "End time must be after start time.");
        }

        session.setTitle(request.getTitle());
        session.setDescription(request.getDescription());
        session.setStartTime(request.getStartTime());
        session.setEndTime(request.getEndTime());
        session.setMeetingUrl(request.getMeetingUrl());

        return mapToDTO(classSessionRepository.save(session));
    }

    @Transactional
    public void deleteSession(Long id) {

        if (!classSessionRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Class session not found with id: " + id);
        }

        classSessionRepository.deleteById(id);
    }

    private ClassSessionDTO mapToDTO(ClassSession session) {

        return new ClassSessionDTO(
                session.getId(),
                session.getCourse() != null
                        ? session.getCourse().getId()
                        : null,
                session.getTitle(),
                session.getDescription(),
                session.getStartTime(),
                session.getEndTime(),
                session.getMeetingUrl()
        );
    }
}