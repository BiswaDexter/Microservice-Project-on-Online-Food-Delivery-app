package com.cts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for token validation responses.
 * <p>
 * Mirrors the response from Authentication Service's /api/auth/validate endpoint.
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
public class TokenValidationResponse {

    /** Whether the token is valid. */
    private boolean valid;

    /** User ID associated with the token. */
    private Long userId;

    /** Username associated with the token. */
    private String username;

    /** User's email. */
    private String email;

    /** User's role. */
    private String role;

    /** Message describing the validation result. */
    private String message;
}
