package com.skillsale.service;

import com.skillsale.dto.artisan.ArtisanProfileDTO;
import com.skillsale.dto.category.ArtCategoryDTO;
import com.skillsale.entity.ArtCategory;
import com.skillsale.entity.Artisan;
import com.skillsale.entity.User;
import com.skillsale.enums.UserRole;
import com.skillsale.enums.VerificationStatus;
import com.skillsale.repository.ArtCategoryRepository;
import com.skillsale.repository.ArtisanRepository;
import com.skillsale.repository.UserRepository;
import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TeamOneCoreServiceTest {

    @Test
    void artisanProfileCanBeCreated() {
        UserRepository userRepository = mock(UserRepository.class);
        ArtisanRepository artisanRepository = mock(ArtisanRepository.class);

        User user = new User("Aditi", "aditi@example.com", "secret123", "9999999999", UserRole.ARTISAN);
        user.setId(1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(artisanRepository.findAll()).thenReturn(Collections.emptyList());
        when(artisanRepository.save(any(Artisan.class))).thenAnswer(invocation -> {
            Artisan artisan = invocation.getArgument(0);
            artisan.setId(10L);
            return artisan;
        });

        ArtisanService service = new ArtisanService(
                artisanRepository,
                userRepository,
                Validation.buildDefaultValidatorFactory().getValidator()
        );

        ArtisanProfileDTO request = new ArtisanProfileDTO();
        request.setBio("I create handcrafted pottery inspired by my village traditions.");
        request.setArtisanStory("I started making clay pieces with my grandmother and now sell them across the region.");
        request.setLocation("Jaipur, Rajasthan");
        request.setArtSpecialization("Terracotta Pottery");

        ArtisanProfileDTO saved = service.createOrUpdateProfile(1L, request);

        assertEquals(VerificationStatus.PENDING, saved.getVerificationStatus());
        assertEquals("Terracotta Pottery", saved.getArtSpecialization());
    }

    @Test
    void categoryCanBeCreated() {
        ArtCategoryRepository repository = mock(ArtCategoryRepository.class);
        when(repository.existsByNameIgnoreCase("Terracotta")).thenReturn(false);
        when(repository.save(any(ArtCategory.class))).thenAnswer(invocation -> {
            ArtCategory category = invocation.getArgument(0);
            category.setId(7L);
            return category;
        });

        ArtCategoryService service = new ArtCategoryService(
                repository,
                Validation.buildDefaultValidatorFactory().getValidator()
        );

        ArtCategoryDTO request = new ArtCategoryDTO();
        request.setName("Terracotta");
        request.setDescription("Handcrafted clay pots and decor");
        request.setRegion("Rajasthan");
        request.setImageUrl("https://example.com/terracotta.jpg");

        ArtCategoryDTO saved = service.createCategory(request);

        assertEquals("Terracotta", saved.getName());
        assertEquals("Rajasthan", saved.getRegion());
    }
}
