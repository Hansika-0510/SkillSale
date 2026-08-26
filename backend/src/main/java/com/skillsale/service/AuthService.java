package com.skillsale.service;

import com.skillsale.dto.auth.LoginRequest;
import com.skillsale.dto.auth.RegisterRequest;
import com.skillsale.dto.auth.UserResponseDTO;
import com.skillsale.entity.User;
import com.skillsale.enums.UserRole;
import com.skillsale.exception.DuplicateEmailException;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.repository.UserRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final Validator validator;

    public AuthService(UserRepository userRepository, Validator validator) {
        this.userRepository = userRepository;
        this.validator = validator;
    }

    public UserResponseDTO register(RegisterRequest request) {
        validateRequest(request);

        String email = request.getEmail() == null ? "" : request.getEmail().trim();
        if (userRepository.existsByEmail(email)) {
            throw new DuplicateEmailException("An account with email '" + email + "' already exists.");
        }

        UserRole role = request.getRole() == null ? UserRole.ARTISAN : request.getRole();

        User user = new User(
                request.getName().trim(),
                email,
                request.getPassword(),
                request.getPhone().trim(),
                role
        );

        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    public UserResponseDTO login(LoginRequest request) {
        validateRequest(request);

        String email = request.getEmail() == null ? "" : request.getEmail().trim();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidDataException("Invalid email or password."));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new InvalidDataException("Invalid email or password.");
        }

        return mapToResponse(user);
    }

    private void validateRequest(Object request) {
        if (request == null) {
            throw new InvalidDataException("Request body cannot be null.");
        }

        Set<ConstraintViolation<Object>> violations = validator.validate(request);
        if (!violations.isEmpty()) {
            throw new InvalidDataException(violations.iterator().next().getMessage());
        }
    }

    private UserResponseDTO mapToResponse(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}
