package com.cts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for authentication responses.
 * <p>
 * Contains the JWT token and user information returned after successful authentication.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    /** JWT access token for authenticating subsequent requests. */
    private String token;

    /** Token type, typically "Bearer". */
    @Builder.Default
    private String tokenType = "Bearer";

    /** Token expiration time in milliseconds. */
    private Long expiresIn;

    /** Authenticated user's ID. */
    private Long userId;

    /** Authenticated user's username. */
    private String username;

    /** Authenticated user's email. */
    private String email;

    /** Authenticated user's role. */
    private String role;

    /** Response message. */
    private String message;
}
