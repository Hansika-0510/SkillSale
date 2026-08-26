package com.skillsale.dto.artisan;

import com.skillsale.enums.VerificationStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ArtisanProfileDTO {

    private Long id;
    private Long userId;
    private String name;
    private String email;
    private String phone;

    @NotBlank(message = "Bio is required")
    @Size(min = 10, max = 1000, message = "Bio must be between 10 and 1000 characters")
    private String bio;

    @NotBlank(message = "Artisan story is required")
    @Size(min = 20, max = 4000, message = "Artisan story must be between 20 and 4000 characters")
    private String artisanStory;

    @NotBlank(message = "Location is required")
    @Size(min = 2, max = 200, message = "Location must be between 2 and 200 characters")
    private String location;

    private String profileImageUrl;

    @NotBlank(message = "Art specialization is required")
    @Size(min = 2, max = 200, message = "Art specialization must be between 2 and 200 characters")
    private String artSpecialization;

    private VerificationStatus verificationStatus;

    public ArtisanProfileDTO() {
    }

    public ArtisanProfileDTO(Long id, Long userId, String name, String email, String phone, String bio,
                            String artisanStory, String location, String profileImageUrl, String artSpecialization,
                            VerificationStatus verificationStatus) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.bio = bio;
        this.artisanStory = artisanStory;
        this.location = location;
        this.profileImageUrl = profileImageUrl;
        this.artSpecialization = artSpecialization;
        this.verificationStatus = verificationStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getArtisanStory() {
        return artisanStory;
    }

    public void setArtisanStory(String artisanStory) {
        this.artisanStory = artisanStory;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public String getArtSpecialization() {
        return artSpecialization;
    }

    public void setArtSpecialization(String artSpecialization) {
        this.artSpecialization = artSpecialization;
    }

    public VerificationStatus getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(VerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
    }
}
