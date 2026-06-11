package com.cts.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for user login requests.
 * <p>
 * Contains credentials required for user authentication.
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
public class LoginRequest {

    /** Username for login. Required. */
    @NotBlank(message = "Username is required")
    private String username;

    /** Password for login. Required. */
    @NotBlank(message = "Password is required")
    private String password;
}
