package com.cts.service;

import com.cts.dto.RestaurantDto;
import com.cts.exception.ResourceNotFoundException;
import com.cts.model.Restaurant;
import com.cts.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
 
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing Restaurant business logic.
 * <p>
 * Provides methods for CRUD operations on restaurants.
 * </p>
 * 
 * <h3>Features:</h3>
 * <ul>
 *   <li>Create new restaurants</li>
 *   <li>Retrieve restaurant by ID or all restaurants</li>
 *   <li>Update restaurant information</li>
 *   <li>Delete restaurants</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class RestaurantService {
 
    private final RestaurantRepository repository;
 
    public RestaurantDto create(RestaurantDto dto) {
        log.info("Creating restaurant: {}", dto.getName());
        Restaurant saved = repository.save(toEntity(dto));
        return toDto(saved);
    }
 
    public RestaurantDto getById(Long id) {
        log.info("Fetching restaurant with id={}", id);
        Restaurant restaurant = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
        return toDto(restaurant);
    }
 
    public List<RestaurantDto> getAll() {
        log.info("Fetching all restaurants");
        return repository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
 
    public RestaurantDto update(Long id, RestaurantDto dto) {
        log.info("Updating restaurant with id={}", id);
 
        Restaurant restaurant = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
 
        restaurant.setName(dto.getName());
        restaurant.setLocation(dto.getLocation());
        restaurant.setCuisine(dto.getCuisine());
        restaurant.setIsOpen(dto.getIsOpen());
        restaurant.setRating(dto.getRating());
 
        return toDto(repository.save(restaurant));
    }
 
    public void delete(Long id) {
        log.warn("Deleting restaurant with id={}", id);
 
        Restaurant restaurant = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
 
        repository.delete(restaurant);
    }
 
    /* ---------- MAPPERS ---------- */
 
    private Restaurant toEntity(RestaurantDto dto) {
        return Restaurant.builder()
                .restaurantId(dto.getRestaurantId())
                .name(dto.getName())
                .location(dto.getLocation())
                .cuisine(dto.getCuisine())
                .rating(dto.getRating())
                .isOpen(dto.getIsOpen())
                .build();
    }
 
    private RestaurantDto toDto(Restaurant restaurant) {
        return RestaurantDto.builder()
                .restaurantId(restaurant.getRestaurantId())
                .name(restaurant.getName())
                .location(restaurant.getLocation())
                .cuisine(restaurant.getCuisine())
                .rating(restaurant.getRating())
                .isOpen(restaurant.getIsOpen())
                .build();
    }
}
 