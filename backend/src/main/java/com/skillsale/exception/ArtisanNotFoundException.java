package com.skillsale.exception;

public class ArtisanNotFoundException extends RuntimeException {
    public ArtisanNotFoundException(String message) {
        super(message);
    }
}
