package com.cts.model;

import com.cts.model.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

/**
 * Entity class representing a User in the authentication system.
 * <p>
 * Implements Spring Security's UserDetails interface for authentication.
 * Maps to the "users" table in the database.
 * </p>
 * 
 * <h3>Database Mapping:</h3>
 * <ul>
 *   <li>Table: users</li>
 *   <li>Primary Key: userId (auto-generated)</li>
 *   <li>Unique constraints: email, username</li>
 *   <li>Role stored as String (EnumType.STRING)</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
@Entity
@Table(name = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails {

    /** Unique identifier for the user. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    /** User's full name. */
    @Column(nullable = false)
    private String name;

    /** User's email address. Must be unique. */
    @Column(nullable = false, unique = true)
    private String email;

    /** User's username for login. Must be unique. */
    @Column(nullable = false, unique = true)
    private String username;

    /** User's encrypted password. */
    @Column(nullable = false)
    private String password;

    /** User's phone number. */
    private String phone;

    /** User's role for authorization. */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    /** Whether the user account is active. */
    @Builder.Default
    private Boolean isActive = true;

    /** Timestamp when the user was created. */
    private LocalDateTime createdAt;

    /** Timestamp when the user was last updated. */
    private LocalDateTime updatedAt;

    /**
     * JPA lifecycle callback executed before entity is persisted.
     * Sets the createdAt and updatedAt timestamps.
     */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    /**
     * JPA lifecycle callback executed before entity is updated.
     * Updates the updatedAt timestamp.
     */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // ===================== UserDetails Implementation =====================

    /**
     * Returns the authorities granted to the user.
     * 
     * @return a collection containing the user's role as a GrantedAuthority
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    /**
     * Returns the username used to authenticate the user.
     * 
     * @return the username
     */
    @Override
    public String getUsername() {
        return username;
    }

    /**
     * Returns the password used to authenticate the user.
     * 
     * @return the encrypted password
     */
    @Override
    public String getPassword() {
        return password;
    }

    /**
     * Indicates whether the user's account has expired.
     * 
     * @return true (accounts never expire in this implementation)
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * Indicates whether the user is locked or unlocked.
     * 
     * @return true if the user is active, false otherwise
     */
    @Override
    public boolean isAccountNonLocked() {
        return isActive;
    }

    /**
     * Indicates whether the user's credentials have expired.
     * 
     * @return true (credentials never expire in this implementation)
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * Indicates whether the user is enabled or disabled.
     * 
     * @return true if the user is active, false otherwise
     */
    @Override
    public boolean isEnabled() {
        return isActive;
    }
}
