package com.skillsale.dto.enrollment;

import java.time.LocalDateTime;

public class EnrollmentDTO {

    private Long id;
    private Long userId;
    private Long courseId;
    private String courseTitle;
    private LocalDateTime enrolledAt;
    private Integer progress;

    public EnrollmentDTO() {
    }

    public EnrollmentDTO(Long id, Long userId, Long courseId,
                         String courseTitle, LocalDateTime enrolledAt,
                         Integer progress) {
        this.id = id;
        this.userId = userId;
        this.courseId = courseId;
        this.courseTitle = courseTitle;
        this.enrolledAt = enrolledAt;
        this.progress = progress;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public LocalDateTime getEnrolledAt() {
        return enrolledAt;
    }

    public void setEnrolledAt(LocalDateTime enrolledAt) {
        this.enrolledAt = enrolledAt;
    }

    public Integer getProgress() {
        return progress;
    }

    public void setProgress(Integer progress) {
        this.progress = progress;
    }
}