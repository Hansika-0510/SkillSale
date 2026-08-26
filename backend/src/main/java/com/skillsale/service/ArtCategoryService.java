package com.skillsale.service;

import com.skillsale.dto.category.ArtCategoryDTO;
import com.skillsale.entity.ArtCategory;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.ArtCategoryRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ArtCategoryService {

    private final ArtCategoryRepository categoryRepository;
    private final Validator validator;

    public ArtCategoryService(ArtCategoryRepository categoryRepository, Validator validator) {
        this.categoryRepository = categoryRepository;
        this.validator = validator;
    }

    public ArtCategoryDTO createCategory(ArtCategoryDTO request) {
        validateRequest(request);

        String normalizedName = request.getName() == null ? "" : request.getName().trim();
        if (categoryRepository.existsByNameIgnoreCase(normalizedName)) {
            throw new InvalidDataException("Category with name '" + normalizedName + "' already exists.");
        }

        ArtCategory category = new ArtCategory(
                normalizedName,
                request.getDescription(),
                request.getRegion(),
                request.getImageUrl()
        );

        return mapToDTO(categoryRepository.save(category));
    }

    public List<ArtCategoryDTO> getAllCategories() {
        return categoryRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public ArtCategoryDTO getCategoryById(Long id) {
        ArtCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        return mapToDTO(category);
    }

    public ArtCategoryDTO updateCategory(Long id, ArtCategoryDTO request) {
        validateRequest(request);

        ArtCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        String normalizedName = request.getName() == null ? "" : request.getName().trim();
        if (!normalizedName.equalsIgnoreCase(category.getName()) && categoryRepository.existsByNameIgnoreCase(normalizedName)) {
            throw new InvalidDataException("Category with name '" + normalizedName + "' already exists.");
        }

        category.setName(normalizedName);
        category.setDescription(request.getDescription());
        category.setRegion(request.getRegion());
        category.setImageUrl(request.getImageUrl());

        return mapToDTO(categoryRepository.save(category));
    }

    public void deleteCategory(Long id) {
        ArtCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        categoryRepository.delete(category);
    }

    private void validateRequest(ArtCategoryDTO request) {
        if (request == null) {
            throw new InvalidDataException("Category data cannot be null.");
        }

        Set<ConstraintViolation<ArtCategoryDTO>> violations = validator.validate(request);
        if (!violations.isEmpty()) {
            throw new InvalidDataException(violations.iterator().next().getMessage());
        }
    }

    private ArtCategoryDTO mapToDTO(ArtCategory category) {
        return new ArtCategoryDTO(
                category.getId(),
                category.getName(),
                category.getDescription(),
                category.getRegion(),
                category.getImageUrl(),
                category.getCreatedAt()
        );
    }
}
