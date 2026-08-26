package com.skillsale.repository;

import com.skillsale.entity.Artisan;
import com.skillsale.enums.VerificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArtisanRepository extends JpaRepository<Artisan, Long> {
    List<Artisan> findByVerificationStatus(VerificationStatus status);
}
