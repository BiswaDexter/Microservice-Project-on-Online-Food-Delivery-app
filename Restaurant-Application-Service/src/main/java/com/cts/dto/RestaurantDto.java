package com.cts.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

/**
 * Data Transfer Object for restaurant operations.
 * <p>
 * Used for both request and response in restaurant CRUD operations.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantDto {
 
    /** Unique identifier for the restaurant. */
    private Long restaurantId;
 
    /** Name of the restaurant. Required. */
    @NotBlank
    private String name;
 
    /** Physical location/address of the restaurant. Required. */
    @NotBlank
    private String location;
 
    /** Type of cuisine served (e.g., Italian, Chinese, Indian). */
    private String cuisine;
 
    /** Whether the restaurant is currently open. Required. */
    @NotNull
    private Boolean isOpen;
 
    /** Average rating of the restaurant (0.0 - 5.0). */
    private Double rating;
}