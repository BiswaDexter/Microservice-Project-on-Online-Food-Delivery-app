package com.cts.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.cts.dto.RestaurantDto;

/**
 * Feign Client interface for communicating with Restaurant-Application-Service.
 * <p>
 * Provides declarative REST client functionality for retrieving restaurant
 * information from the Restaurant microservice via Eureka service discovery.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@FeignClient(name = "Restaurant-Application-Service", fallback = RestaurantClientFallback.class)
public interface RestaurantClient {

    /**
     * Retrieves a restaurant by its unique identifier.
     * 
     * @param id the unique identifier of the restaurant
     * @return RestaurantDto containing restaurant details
     */
    @GetMapping("/api/restaurants/{id}")
    RestaurantDto getRestaurant(@PathVariable Long id);
}
