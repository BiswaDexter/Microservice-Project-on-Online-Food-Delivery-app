package com.cts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Restaurant information.
 * <p>
 * Used to receive restaurant data from Restaurant-Application-Service via Feign client.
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

    /** Name of the restaurant. */
    private String name;

    /** Physical location/address of the restaurant. */
    private String location;

    /** Type of cuisine served. */
    private String cuisine;

    /** Whether the restaurant is currently open. */
    private Boolean isOpen;

    /** Average customer rating. */
    private Double rating;
}
