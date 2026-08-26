package com.skillsale.repository;

import com.skillsale.entity.Artisan;
import com.skillsale.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByArtisan(Artisan artisan);
}
