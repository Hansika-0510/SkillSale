package com.skillsale.service;

import com.skillsale.dto.product.ProductDTO;
import com.skillsale.entity.ArtCategory;
import com.skillsale.entity.Artisan;
import com.skillsale.entity.Product;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.ArtCategoryRepository;
import com.skillsale.repository.ArtisanRepository;
import com.skillsale.repository.ProductRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ArtisanRepository artisanRepository;
    private final ArtCategoryRepository categoryRepository;
    private final Validator validator;

    public ProductService(ProductRepository productRepository,
                          ArtisanRepository artisanRepository,
                          ArtCategoryRepository categoryRepository,
                          Validator validator) {
        this.productRepository = productRepository;
        this.artisanRepository = artisanRepository;
        this.categoryRepository = categoryRepository;
        this.validator = validator;
    }

    public ProductDTO createProduct(Long artisanId, Long categoryId, ProductDTO request) {
        validateRequest(request);

        Artisan artisan = artisanRepository.findById(artisanId)
                .orElseThrow(() -> new ResourceNotFoundException("Artisan not found with id: " + artisanId));
        ArtCategory category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));

        Product product = new Product(
                artisan,
                category,
                request.getName().trim(),
                request.getDescription(),
                request.getProductStory(),
                request.getPrice(),
                request.getQuantity(),
                request.getAvailability() == null ? true : request.getAvailability(),
                request.getImageUrl(),
                request.getVideoUrl()
        );

        if (request.getPublicationStatus() != null) {
            product.setPublicationStatus(request.getPublicationStatus());
        }

        return mapToDTO(productRepository.save(product));
    }

    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return mapToDTO(product);
    }

    public List<ProductDTO> getProductsByArtisan(Long artisanId) {
        Artisan artisan = artisanRepository.findById(artisanId)
                .orElseThrow(() -> new ResourceNotFoundException("Artisan not found with id: " + artisanId));
        return productRepository.findByArtisan(artisan).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<ProductDTO> getAllPublishedProducts() {
        return productRepository.findAll().stream()
                .filter(product -> product.getPublicationStatus() == Product.PublicationStatus.PUBLISHED)
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> getPublishedMarketplaceProducts(String category, Double minPrice, Double maxPrice,
                                                          String sortBy, String direction) {
        return productRepository.findAll().stream()
                .filter(product -> product.getPublicationStatus() == Product.PublicationStatus.PUBLISHED)
                .filter(product -> category == null || category.isBlank() ||
                        (product.getCategory() != null && product.getCategory().getName().equalsIgnoreCase(category)))
                .filter(product -> minPrice == null || product.getPrice().doubleValue() >= minPrice)
                .filter(product -> maxPrice == null || product.getPrice().doubleValue() <= maxPrice)
                .sorted((a, b) -> {
                    int comparison = switch (sortBy == null ? "createdAt" : sortBy) {
                        case "price" -> Double.compare(a.getPrice().doubleValue(), b.getPrice().doubleValue());
                        case "name" -> a.getName().compareToIgnoreCase(b.getName());
                        default -> a.getCreatedAt().compareTo(b.getCreatedAt());
                    };
                    return "desc".equalsIgnoreCase(direction) ? -comparison : comparison;
                })
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> searchPublishedProducts(String keyword) {
        String normalized = keyword == null ? "" : keyword.trim();
        if (normalized.isEmpty()) {
            return getAllPublishedProducts();
        }

        return productRepository.findAll().stream()
                .filter(product -> product.getPublicationStatus() == Product.PublicationStatus.PUBLISHED)
                .filter(product ->
                        (product.getName() != null && product.getName().toLowerCase().contains(normalized.toLowerCase())) ||
                        (product.getDescription() != null && product.getDescription().toLowerCase().contains(normalized.toLowerCase())) ||
                        (product.getCategory() != null && product.getCategory().getName() != null &&
                                product.getCategory().getName().toLowerCase().contains(normalized.toLowerCase())))
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO updateProduct(Long id, ProductDTO request) {
        validateRequest(request);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        if (request.getCategoryId() != null && !request.getCategoryId().equals(product.getCategory().getId())) {
            ArtCategory category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + request.getCategoryId()));
            product.setCategory(category);
        }

        product.setName(request.getName().trim());
        product.setDescription(request.getDescription());
        product.setProductStory(request.getProductStory());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setAvailability(request.getAvailability());
        product.setImageUrl(request.getImageUrl());
        product.setVideoUrl(request.getVideoUrl());

        if (request.getPublicationStatus() != null) {
            product.setPublicationStatus(request.getPublicationStatus());
        }

        return mapToDTO(productRepository.save(product));
    }

    public ProductDTO publishProduct(Long id, boolean publish) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        product.setPublicationStatus(publish ? Product.PublicationStatus.PUBLISHED : Product.PublicationStatus.UNPUBLISHED);
        return mapToDTO(productRepository.save(product));
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        productRepository.delete(product);
    }

    private void validateRequest(ProductDTO request) {
        if (request == null) {
            throw new InvalidDataException("Product data cannot be null.");
        }

        Set<ConstraintViolation<ProductDTO>> violations = validator.validate(request);
        if (!violations.isEmpty()) {
            throw new InvalidDataException(violations.iterator().next().getMessage());
        }
    }

    private ProductDTO mapToDTO(Product product) {
        return new ProductDTO(
                product.getId(),
                product.getArtisan() != null ? product.getArtisan().getId() : null,
                product.getCategory() != null ? product.getCategory().getId() : null,
                product.getName(),
                product.getDescription(),
                product.getProductStory(),
                product.getPrice(),
                product.getQuantity(),
                product.getAvailability(),
                product.getImageUrl(),
                product.getVideoUrl(),
                product.getPublicationStatus(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}
