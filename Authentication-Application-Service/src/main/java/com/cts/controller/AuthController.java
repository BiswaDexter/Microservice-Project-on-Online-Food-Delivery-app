package com.cts.controller;

import com.cts.dto.*;
import com.cts.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for authentication operations.
 * <p>
 * Provides endpoints for user registration, login, and user management.
 * </p>
 * 
 * <h3>Public Endpoints:</h3>
 * <ul>
 *   <li>POST /api/auth/register - Register a new user</li>
 *   <li>POST /api/auth/login - Login and get JWT token</li>
 * </ul>
 * 
 * <h3>Protected Endpoints (Admin only):</h3>
 * <ul>
 *   <li>GET /api/users - Get all users</li>
 *   <li>GET /api/users/{id} - Get user by ID</li>
 *   <li>DELETE /api/users/{id} - Delete a user</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Registers a new user.
     * 
     * @param request the registration request
     * @return the authentication response with JWT token
     */
    @PostMapping("/api/auth/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        log.info("Received registration request for user: {}", request.getUsername());
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Authenticates a user and returns a JWT token.
     * 
     * @param request the login request
     * @return the authentication response with JWT token
     */
    @PostMapping("/api/auth/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        log.info("Received login request for user: {}", request.getUsername());
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    /**
     * Retrieves all users (admin only).
     * 
     * @return list of all users
     */
    @GetMapping("/api/users")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        log.info("Received request to get all users");
        return ResponseEntity.ok(authService.getAllUsers());
    }

    /**
     * Retrieves a user by ID (admin only).
     * 
     * @param id the user ID
     * @return the user details
     */
    @GetMapping("/api/users/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        log.info("Received request to get user: {}", id);
        return ResponseEntity.ok(authService.getUserById(id));
    }

    /**
     * Deletes a user (admin only).
     * 
     * @param id the user ID to delete
     * @return no content response
     */
    @DeleteMapping("/api/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        log.info("Received request to delete user: {}", id);
        authService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Validates a JWT token.
     * <p>
     * This endpoint is used by other microservices to validate tokens
     * and get user information without requiring full authentication.
     * </p>
     * 
     * @param authHeader the Authorization header containing the Bearer token
     * @return TokenValidationResponse with validation result and user details
     */
    @GetMapping("/api/auth/validate")
    public ResponseEntity<TokenValidationResponse> validateToken(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        log.info("Received token validation request");
        
        // Check if Authorization header is present
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            log.warn("Token validation failed: Missing or invalid Authorization header");
            return ResponseEntity.badRequest().body(
                    TokenValidationResponse.builder()
                            .valid(false)
                            .message("Missing or invalid Authorization header. Expected: Bearer <token>")
                            .build()
            );
        }
        
        // Extract token (remove "Bearer " prefix)
        String token = authHeader.substring(7);
        
        // Validate token
        TokenValidationResponse response = authService.validateToken(token);
        
        if (response.isValid()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
}
