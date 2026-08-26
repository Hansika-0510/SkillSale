package com.skillsale.service;

import com.skillsale.dto.review.ReviewDTO;
import com.skillsale.entity.Product;
import com.skillsale.entity.Review;
import com.skillsale.entity.User;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.ProductRepository;
import com.skillsale.repository.ReviewRepository;
import com.skillsale.repository.UserRepository;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final Validator validator;

    public ReviewService(ReviewRepository reviewRepository,
                         ProductRepository productRepository,
                         UserRepository userRepository,
                         Validator validator) {
        this.reviewRepository = reviewRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.validator = validator;
    }

    public List<ReviewDTO> getReviewsByProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

        return reviewRepository.findByProduct(product).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public ReviewDTO createReview(Long productId, ReviewDTO request) {
        if (request == null) {
            throw new InvalidDataException("Review data cannot be null.");
        }

        var violations = validator.validate(request);
        if (!violations.isEmpty()) {
            throw new InvalidDataException(violations.iterator().next().getMessage());
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + request.getUserId()));

        Review review = new Review(user, product, request.getRating(), request.getComment());
        return mapToDTO(reviewRepository.save(review));
    }

    private ReviewDTO mapToDTO(Review review) {
        return new ReviewDTO(
                review.getId(),
                review.getUser() != null ? review.getUser().getId() : null,
                review.getProduct() != null ? review.getProduct().getId() : null,
                review.getRating(),
                review.getComment(),
                review.getCreatedAt()
        );
    }
}
