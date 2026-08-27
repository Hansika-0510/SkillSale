package com.skillsale.repository;

import com.skillsale.entity.Certificate;
import com.skillsale.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    Optional<Certificate> findByEnrollment(Enrollment enrollment);

    Optional<Certificate> findByCertificateNumber(String certificateNumber);

    boolean existsByEnrollment(Enrollment enrollment);
}