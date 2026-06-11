package com.cts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for user information responses.
 * <p>
 * Contains user details without sensitive information like passwords.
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
public class UserDto {

    /** User's unique identifier. */
    private Long userId;

    /** User's full name. */
    private String name;

    /** User's email address. */
    private String email;

    /** User's username. */
    private String username;

    /** User's phone number. */
    private String phone;

    /** User's role. */
    private String role;

    /** Whether the user account is active. */
    private Boolean isActive;

    /** Timestamp when the user was created. */
    private LocalDateTime createdAt;
}
