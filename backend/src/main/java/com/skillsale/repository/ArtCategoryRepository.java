package com.skillsale.repository;

import com.skillsale.entity.ArtCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtCategoryRepository extends JpaRepository<ArtCategory, Long> {
    boolean existsByNameIgnoreCase(String name);
}
