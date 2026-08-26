package com.skillsale.controller;

import com.skillsale.dto.artisan.ArtisanProfileDTO;
import com.skillsale.service.ArtisanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/artisans")
public class ArtisanController {

    private final ArtisanService artisanService;

    public ArtisanController(ArtisanService artisanService) {
        this.artisanService = artisanService;
    }

    @PostMapping("/users/{userId}/profile")
    public ResponseEntity<ArtisanProfileDTO> createOrUpdateProfile(@PathVariable Long userId,
                                                                  @Valid @RequestBody ArtisanProfileDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(artisanService.createOrUpdateProfile(userId, request));
    }

    @GetMapping("/{artisanId}")
    public ResponseEntity<ArtisanProfileDTO> getProfileById(@PathVariable Long artisanId) {
        return ResponseEntity.ok(artisanService.getProfileById(artisanId));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<ArtisanProfileDTO> getProfileByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(artisanService.getProfileByUserId(userId));
    }
}
