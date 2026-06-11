package com.cts.service;

import com.cts.dto.*;
import com.cts.exception.UserAlreadyExistsException;
import com.cts.model.User;
import com.cts.model.enums.Role;
import com.cts.repository.UserRepository;
import com.cts.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for authentication and user management.
 * <p>
 * Provides methods for user registration, login, and user management.
 * </p>
 * 
 * <h3>Features:</h3>
 * <ul>
 *   <li>User registration with password encryption</li>
 *   <li>User login with JWT token generation</li>
 *   <li>User management (get, list, delete)</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    /**
     * Registers a new user.
     * 
     * @param request the registration request
     * @return authentication response with JWT token
     * @throws UserAlreadyExistsException if username or email already exists
     */
    public AuthResponse register(RegisterRequest request) {
        log.info("Registering new user: {}", request.getUsername());

        // Check if username already exists
        if (userRepository.existsByUsername(request.getUsername())) {
            log.warn("Registration failed: Username already exists: {}", request.getUsername());
            throw new UserAlreadyExistsException("Username already exists: " + request.getUsername());
        }

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("Registration failed: Email already exists: {}", request.getEmail());
            throw new UserAlreadyExistsException("Email already exists: " + request.getEmail());
        }

        // Determine role (default to CUSTOMER)
        Role role = Role.CUSTOMER;
        if (request.getRole() != null && !request.getRole().isBlank()) {
            try {
                role = Role.valueOf(request.getRole().toUpperCase());
            } catch (IllegalArgumentException e) {
                log.warn("Invalid role specified: {}, defaulting to CUSTOMER", request.getRole());
            }
        }

        // Create and save user
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(role)
                .isActive(true)
                .build();

        User savedUser = userRepository.save(user);
        log.info("User registered successfully: {}", savedUser.getUsername());

        // Generate JWT token
        String token = jwtService.generateToken(savedUser);

        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .expiresIn(jwtService.getExpirationTime())
                .userId(savedUser.getUserId())
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .role(savedUser.getRole().name())
                .message("User registered successfully")
                .build();
    }

    /**
     * Authenticates a user and generates a JWT token.
     * 
     * @param request the login request
     * @return authentication response with JWT token
     * @throws AuthenticationException if authentication fails
     */
    public AuthResponse login(LoginRequest request) {
        log.info("Login attempt for user: {}", request.getUsername());

        // Authenticate user
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // Get user and generate token
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user);
        log.info("User logged in successfully: {}", user.getUsername());

        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .expiresIn(jwtService.getExpirationTime())
                .userId(user.getUserId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .message("Login successful")
                .build();
    }

    /**
     * Retrieves all users (admin only).
     * 
     * @return list of all users
     */
    public List<UserDto> getAllUsers() {
        log.debug("Fetching all users");
        List<UserDto> users = userRepository.findAll().stream()
                .map(this::toUserDto)
                .toList();
        log.info("Retrieved {} users", users.size());
        return users;
    }

    /**
     * Retrieves a user by ID.
     * 
     * @param userId the user ID
     * @return the user DTO
     */
    public UserDto getUserById(Long userId) {
        log.debug("Fetching user by id: {}", userId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        return toUserDto(user);
    }

    /**
     * Deletes a user by ID (admin only).
     * 
     * @param userId the user ID to delete
     */
    public void deleteUser(Long userId) {
        log.info("Deleting user: {}", userId);
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found: " + userId);
        }
        userRepository.deleteById(userId);
        log.info("User deleted: {}", userId);
    }

    /**
     * Converts User entity to UserDto.
     * 
     * @param user the User entity
     * @return the UserDto
     */
    private UserDto toUserDto(User user) {
        return UserDto.builder()
                .userId(user.getUserId())
                .name(user.getName())
                .email(user.getEmail())
                .username(user.getUsername())
                .phone(user.getPhone())
                .role(user.getRole().name())
                .isActive(user.getIsActive())
                .createdAt(user.getCreatedAt())
                .build();
    }

    /**
     * Validates a JWT token and returns user information.
     * <p>
     * This endpoint is used by other microservices to validate tokens.
     * </p>
     * 
     * @param token the JWT token (without "Bearer " prefix)
     * @return TokenValidationResponse with user details if valid
     */
    public TokenValidationResponse validateToken(String token) {
        log.info("Validating token");
        
        try {
            // Extract username from token
            String username = jwtService.extractUsername(token);
            
            if (username == null) {
                log.warn("Token validation failed: Could not extract username");
                return TokenValidationResponse.builder()
                        .valid(false)
                        .message("Invalid token: Could not extract username")
                        .build();
            }
            
            // Find user in database
            User user = userRepository.findByUsername(username)
                    .orElse(null);
            
            if (user == null) {
                log.warn("Token validation failed: User not found: {}", username);
                return TokenValidationResponse.builder()
                        .valid(false)
                        .message("Invalid token: User not found")
                        .build();
            }
            
            // Validate token against user
            if (!jwtService.isTokenValid(token, user)) {
                log.warn("Token validation failed: Token expired or invalid for user: {}", username);
                return TokenValidationResponse.builder()
                        .valid(false)
                        .message("Token expired or invalid")
                        .build();
            }
            
            // Token is valid
            log.info("Token validated successfully for user: {}", username);
            return TokenValidationResponse.builder()
                    .valid(true)
                    .userId(user.getUserId())
                    .username(user.getUsername())
                    .email(user.getEmail())
                    .role(user.getRole().name())
                    .message("Token is valid")
                    .build();
                    
        } catch (Exception e) {
            log.error("Token validation error: {}", e.getMessage());
            return TokenValidationResponse.builder()
                    .valid(false)
                    .message("Token validation failed: " + e.getMessage())
                    .build();
        }
    }
}
