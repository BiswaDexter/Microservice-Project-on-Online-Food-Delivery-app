package com.cts.feignclient;

import com.cts.dto.RestaurantDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Fallback implementation for RestaurantClient.
 * <p>
 * Provides default responses when the Restaurant-Application-Service is unavailable.
 * Used by Resilience4j Circuit Breaker to handle failures gracefully.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-11
 */
@Slf4j
@Component
public class RestaurantClientFallback implements RestaurantClient {

    /**
     * Fallback method for getRestaurant when Restaurant service is unavailable.
     * 
     * @param id the restaurant ID that was requested
     * @return a default RestaurantDto with unavailable message
     */
    @Override
    public RestaurantDto getRestaurant(Long id) {
        log.warn("Circuit Breaker activated: Restaurant service unavailable for restaurant ID: {}", id);
        return RestaurantDto.builder()
                .restaurantId(id)
                .name("Restaurant Service Unavailable")
                .location("N/A")
                .cuisine("N/A")
                .isOpen(false)
                .rating(0.0)
                .build();
    }
}
