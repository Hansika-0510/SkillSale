package com.skillsale.controller;

import com.skillsale.dto.certificate.CertificateDTO;
import com.skillsale.service.CertificateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CertificateController {

    private final CertificateService certificateService;

    public CertificateController(CertificateService certificateService) {
        this.certificateService = certificateService;
    }

    @PostMapping("/enrollments/{enrollmentId}/certificate")
    public ResponseEntity<CertificateDTO> issueCertificate(
            @PathVariable Long enrollmentId) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(certificateService.issueCertificate(enrollmentId));
    }

    @GetMapping("/certificates/{id}")
    public ResponseEntity<CertificateDTO> getCertificateById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                certificateService.getCertificateById(id)
        );
    }

    @GetMapping("/enrollments/{enrollmentId}/certificate")
    public ResponseEntity<CertificateDTO> getCertificateByEnrollment(
            @PathVariable Long enrollmentId) {

        return ResponseEntity.ok(
                certificateService.getCertificateByEnrollment(enrollmentId)
        );
    }

    @GetMapping("/users/{userId}/certificates")
    public ResponseEntity<List<CertificateDTO>> getUserCertificates(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                certificateService.getCertificatesByUser(userId)
        );
    }
}