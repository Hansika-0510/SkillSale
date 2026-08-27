package com.skillsale.service;

import com.skillsale.entity.Course;
import com.skillsale.entity.Lesson;
import com.skillsale.repository.LessonRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LessonService {

    private final LessonRepository lessonRepository;
    private final EntityManager entityManager;

    public LessonService(LessonRepository lessonRepository,
                         EntityManager entityManager) {
        this.lessonRepository = lessonRepository;
        this.entityManager = entityManager;
    }

    public Lesson createLesson(Lesson lesson) {

        if (lesson.getCourse() == null || lesson.getCourse().getId() == null) {
            throw new RuntimeException("Course ID is required");
        }

        Long courseId = lesson.getCourse().getId();

        Course course = entityManager.getReference(Course.class, courseId);

        lesson.setCourse(course);

        return lessonRepository.save(lesson);
    }

    public List<Lesson> getLessonsByCourse(Long courseId) {
        return lessonRepository.findByCourseIdOrderByLessonOrder(courseId);
    }

    public Lesson getLessonById(Long id) {
        return lessonRepository.findById(id).orElse(null);
    }

    public Lesson updateLesson(Long id, Lesson lesson) {

        Lesson existing = lessonRepository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setTitle(lesson.getTitle());
        existing.setDescription(lesson.getDescription());
        existing.setVideoUrl(lesson.getVideoUrl());
        existing.setLessonOrder(lesson.getLessonOrder());

        if (lesson.getCourse() != null && lesson.getCourse().getId() != null) {
            Course course = entityManager.getReference(
                    Course.class,
                    lesson.getCourse().getId()
            );

            existing.setCourse(course);
        }

        return lessonRepository.save(existing);
    }

    public void deleteLesson(Long id) {
        lessonRepository.deleteById(id);
    }
}