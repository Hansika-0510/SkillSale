package com.skillsale.dto.certificate;

import java.time.LocalDateTime;

public class CertificateDTO {

    private Long id;
    private Long enrollmentId;
    private Long userId;
    private Long courseId;
    private String courseTitle;
    private String certificateNumber;
    private LocalDateTime issuedAt;

    public CertificateDTO() {
    }

    public CertificateDTO(Long id,
                          Long enrollmentId,
                          Long userId,
                          Long courseId,
                          String courseTitle,
                          String certificateNumber,
                          LocalDateTime issuedAt) {
        this.id = id;
        this.enrollmentId = enrollmentId;
        this.userId = userId;
        this.courseId = courseId;
        this.courseTitle = courseTitle;
        this.certificateNumber = certificateNumber;
        this.issuedAt = issuedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(Long enrollmentId) {
        this.enrollmentId = enrollmentId;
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

    public String getCertificateNumber() {
        return certificateNumber;
    }

    public void setCertificateNumber(String certificateNumber) {
        this.certificateNumber = certificateNumber;
    }

    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(LocalDateTime issuedAt) {
        this.issuedAt = issuedAt;
    }
}