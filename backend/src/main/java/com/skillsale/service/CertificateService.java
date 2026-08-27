package com.skillsale.service;

import com.skillsale.dto.certificate.CertificateDTO;
import com.skillsale.entity.Certificate;
import com.skillsale.entity.Enrollment;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.CertificateRepository;
import com.skillsale.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CertificateService {

    private final CertificateRepository certificateRepository;
    private final EnrollmentRepository enrollmentRepository;

    public CertificateService(CertificateRepository certificateRepository,
                              EnrollmentRepository enrollmentRepository) {
        this.certificateRepository = certificateRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Transactional
    public CertificateDTO issueCertificate(Long enrollmentId) {

        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Enrollment not found with id: " + enrollmentId));

        if (enrollment.getProgress() == null || enrollment.getProgress() < 100) {
            throw new InvalidDataException(
                    "Certificate can be issued only after completing the course.");
        }

        if (certificateRepository.existsByEnrollment(enrollment)) {
            throw new InvalidDataException(
                    "Certificate has already been issued for this enrollment.");
        }

        String certificateNumber = "CERT-" +
                UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Certificate certificate =
                new Certificate(enrollment, certificateNumber);

        return mapToDTO(certificateRepository.save(certificate));
    }

    public CertificateDTO getCertificateById(Long id) {

        Certificate certificate = certificateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Certificate not found with id: " + id));

        return mapToDTO(certificate);
    }

    public CertificateDTO getCertificateByEnrollment(Long enrollmentId) {

        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Enrollment not found with id: " + enrollmentId));

        Certificate certificate = certificateRepository.findByEnrollment(enrollment)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Certificate not found for enrollment id: " + enrollmentId));

        return mapToDTO(certificate);
    }

    public List<CertificateDTO> getCertificatesByUser(Long userId) {

        return certificateRepository.findAll()
                .stream()
                .filter(certificate ->
                        certificate.getEnrollment() != null &&
                        certificate.getEnrollment().getUser() != null &&
                        certificate.getEnrollment().getUser().getId().equals(userId))
                .map(this::mapToDTO)
                .toList();
    }

    private CertificateDTO mapToDTO(Certificate certificate) {

        Enrollment enrollment = certificate.getEnrollment();

        return new CertificateDTO(
                certificate.getId(),
                enrollment != null ? enrollment.getId() : null,
                enrollment != null && enrollment.getUser() != null
                        ? enrollment.getUser().getId()
                        : null,
                enrollment != null && enrollment.getCourse() != null
                        ? enrollment.getCourse().getId()
                        : null,
                enrollment != null && enrollment.getCourse() != null
                        ? enrollment.getCourse().getTitle()
                        : null,
                certificate.getCertificateNumber(),
                certificate.getIssuedAt()
        );
    }
}