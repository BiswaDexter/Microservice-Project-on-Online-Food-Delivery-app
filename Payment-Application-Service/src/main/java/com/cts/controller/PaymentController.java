package com.cts.controller;

import com.cts.dto.*;
import com.cts.model.enums.*;
import com.cts.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;

/**
 * REST Controller for managing payment operations.
 * <p>
 * Provides endpoints for CRUD operations on payments.
 * Validates orders via Feign client before processing payments.
 * </p>
 * 
 * <h3>Endpoints:</h3>
 * <ul>
 *   <li>POST /api/payments - Create a new payment</li>
 *   <li>GET /api/payments/{id} - Get payment by ID</li>
 *   <li>GET /api/payments/order/{orderId} - Get payment by order ID</li>
 *   <li>GET /api/payments - Get all payments</li>
 *   <li>PUT /api/payments/{id}/status - Update payment status</li>
 *   <li>DELETE /api/payments/{id} - Delete a payment</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Slf4j
@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
 
    private final PaymentService service;
 
    @PostMapping
    public ResponseEntity<PaymentResponseDto> create(
            @Valid @RequestBody PaymentRequestDto dto) {
 
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
 
    @GetMapping("/order/{orderId}")
    public ResponseEntity<PaymentResponseDto> getByOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(service.getByOrderId(orderId));
    }
 
    @GetMapping
    public ResponseEntity<List<PaymentResponseDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
 
    @PutMapping("/{id}/status")
    public ResponseEntity<PaymentResponseDto> updateStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus status) {
 
        return ResponseEntity.ok(service.updateStatus(id, status));
    }
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}