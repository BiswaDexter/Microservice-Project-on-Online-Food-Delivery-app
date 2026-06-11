package com.cts.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cts.dto.DeliveryRequestDto;
import com.cts.dto.DeliveryResponseDto;
import com.cts.model.enums.DeliveryStatus;
import com.cts.service.DeliveryService;
import java.util.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * REST Controller for managing delivery operations.
 * <p>
 * Provides endpoints for CRUD operations on deliveries.
 * Validates orders via Feign client before creating deliveries.
 * </p>
 * 
 * <h3>Endpoints:</h3>
 * <ul>
 *   <li>POST /api/deliveries - Create a new delivery</li>
 *   <li>GET /api/deliveries/{id} - Get delivery by ID</li>
 *   <li>GET /api/deliveries - Get all deliveries</li>
 *   <li>PUT /api/deliveries/{id}/status - Update delivery status</li>
 *   <li>DELETE /api/deliveries/{id} - Delete a delivery</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Slf4j
@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {
 
    private final DeliveryService service;
 
    @PostMapping
    public ResponseEntity<DeliveryResponseDto> create(
            @Valid @RequestBody DeliveryRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<DeliveryResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
 
    @GetMapping
    public ResponseEntity<List<DeliveryResponseDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
 
    @PutMapping("/{id}/status")
    public ResponseEntity<DeliveryResponseDto> updateStatus(
            @PathVariable Long id,
            @RequestParam DeliveryStatus status) {
        return ResponseEntity.ok(service.updateStatus(id, status));
    }
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}


