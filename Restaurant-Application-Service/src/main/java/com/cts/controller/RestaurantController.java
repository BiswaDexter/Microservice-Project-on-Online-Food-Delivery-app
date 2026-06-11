package com.cts.controller;

import com.cts.dto.RestaurantDto;
import com.cts.service.RestaurantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;

/**
 * REST Controller for managing restaurant operations.
 * <p>
 * Provides endpoints for CRUD operations on restaurants.
 * </p>
 * 
 * <h3>Endpoints:</h3>
 * <ul>
 *   <li>POST /api/restaurants - Create a new restaurant</li>
 *   <li>GET /api/restaurants/{id} - Get restaurant by ID</li>
 *   <li>GET /api/restaurants - Get all restaurants</li>
 *   <li>PUT /api/restaurants/{id} - Update a restaurant</li>
 *   <li>DELETE /api/restaurants/{id} - Delete a restaurant</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
@Slf4j
public class RestaurantController {
 
    private final RestaurantService service;
 
    @PostMapping
    public ResponseEntity<RestaurantDto> create(
            @Valid @RequestBody RestaurantDto dto) {
 
        log.info("Received create restaurant request");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
 
    @GetMapping
    public ResponseEntity<List<RestaurantDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
 
    @PutMapping("/{id}")
    public ResponseEntity<RestaurantDto> update(
            @PathVariable Long id,
            @Valid @RequestBody RestaurantDto dto) {
 
        return ResponseEntity.ok(service.update(id, dto));
    }
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}