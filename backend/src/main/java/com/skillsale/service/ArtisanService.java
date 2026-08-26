package com.skillsale.service;

import com.skillsale.dto.artisan.ArtisanProfileDTO;
import com.skillsale.entity.Artisan;
import com.skillsale.entity.User;
import com.skillsale.enums.VerificationStatus;
import com.skillsale.exception.ArtisanNotFoundException;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.repository.ArtisanRepository;
import com.skillsale.repository.UserRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class ArtisanService {

    private final ArtisanRepository artisanRepository;
    private final UserRepository userRepository;
    private final Validator validator;

    public ArtisanService(ArtisanRepository artisanRepository, UserRepository userRepository, Validator validator) {
        this.artisanRepository = artisanRepository;
        this.userRepository = userRepository;
        this.validator = validator;
    }

    public ArtisanProfileDTO createOrUpdateProfile(Long userId, ArtisanProfileDTO request) {
        if (request == null) {
            throw new InvalidDataException("Artisan profile data cannot be null.");
        }

        Set<ConstraintViolation<ArtisanProfileDTO>> violations = validator.validate(request);
        if (!violations.isEmpty()) {
            throw new InvalidDataException(violations.iterator().next().getMessage());
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new InvalidDataException("User not found with id: " + userId));

        Artisan artisan = artisanRepository.findAll()
                .stream()
                .filter(existing -> existing.getUser() != null && existing.getUser().getId().equals(userId))
                .findFirst()
                .orElse(new Artisan());

        if (artisan.getId() == null) {
            artisan.setUser(user);
            artisan.setVerificationStatus(VerificationStatus.PENDING);
        }

        artisan.setBio(request.getBio());
        artisan.setArtisanStory(request.getArtisanStory());
        artisan.setLocation(request.getLocation());
        artisan.setProfileImageUrl(request.getProfileImageUrl());
        artisan.setArtSpecialization(request.getArtSpecialization());

        if (artisan.getVerificationStatus() == null) {
            artisan.setVerificationStatus(VerificationStatus.PENDING);
        }

        Artisan savedArtisan = artisanRepository.save(artisan);
        return mapToDTO(savedArtisan);
    }

    public ArtisanProfileDTO getProfileById(Long artisanId) {
        Artisan artisan = artisanRepository.findById(artisanId)
                .orElseThrow(() -> new ArtisanNotFoundException("Artisan not found with id: " + artisanId));
        return mapToDTO(artisan);
    }

    public ArtisanProfileDTO getProfileByUserId(Long userId) {
        Long artisanId = getArtisanIdByUserId(userId);
        return getProfileById(artisanId);
    }

    private Long getArtisanIdByUserId(Long userId) {
        return artisanRepository.findAll()
                .stream()
                .filter(artisan -> artisan.getUser() != null && artisan.getUser().getId().equals(userId))
                .map(Artisan::getId)
                .findFirst()
                .orElseThrow(() -> new ArtisanNotFoundException("Artisan profile not found for user id: " + userId));
    }

    private ArtisanProfileDTO mapToDTO(Artisan artisan) {
        return new ArtisanProfileDTO(
                artisan.getId(),
                artisan.getUser() != null ? artisan.getUser().getId() : null,
                artisan.getUser() != null ? artisan.getUser().getName() : null,
                artisan.getUser() != null ? artisan.getUser().getEmail() : null,
                artisan.getUser() != null ? artisan.getUser().getPhone() : null,
                artisan.getBio(),
                artisan.getArtisanStory(),
                artisan.getLocation(),
                artisan.getProfileImageUrl(),
                artisan.getArtSpecialization(),
                artisan.getVerificationStatus()
        );
    }
}
