package com.cts.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Customer information.
 * <p>
 * This DTO is used to transfer customer data between the API layer and clients.
 * It includes validation constraints to ensure data integrity.
 * </p>
 * 
 * <h3>Validation Rules:</h3>
 * <ul>
 *   <li>Name: Required, 2-100 characters</li>
 *   <li>Email: Required, must be valid email format</li>
 *   <li>Phone: Required, 10-15 characters</li>
 *   <li>Address: Optional, max 255 characters</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDto {
    
    /** Unique identifier for the customer */
    private Long customerId;

    /** Customer's full name (required, 2-100 characters) */
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    /** Customer's email address (required, must be valid format) */
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    /** Customer's phone number (required, 10-15 characters) */
    @NotBlank(message = "Phone is required")
    @Size(min = 10, max = 15, message = "Phone must be between 10 and 15 characters")
    private String phone;

    /** Customer's address (optional, max 255 characters) */
    @Size(max = 255, message = "Address cannot exceed 255 characters")
    private String address;
}
