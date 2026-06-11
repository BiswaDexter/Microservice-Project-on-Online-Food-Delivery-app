 package com.cts.controller;

import com.cts.dto.OrderRequestDto;
import com.cts.dto.OrderResponseDto;
import com.cts.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing Order resources.
 * <p>
 * Provides RESTful API endpoints for CRUD operations on orders.
 * All endpoints are prefixed with {@code /api/orders}.
 * </p>
 * 
 * <h3>Available Endpoints:</h3>
 * <ul>
 *   <li>POST /api/orders - Create a new order</li>
 *   <li>GET /api/orders - Retrieve all orders</li>
 *   <li>GET /api/orders/{orderId} - Retrieve an order by ID</li>
 *   <li>GET /api/orders/customer/{customerId} - Retrieve orders by customer</li>
 *   <li>PUT /api/orders/{orderId} - Update an existing order</li>
 *   <li>DELETE /api/orders/{orderId} - Delete an order</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Slf4j
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    /**
     * Creates a new order.
     * <p>
     * The order status defaults to CREATED and createdAt timestamp is set automatically.
     * The customer is validated via Feign client call to Customer-Application-Service.
     * </p>
     * 
     * @param dto the order request containing customerId, items, and totalAmount
     * @return ResponseEntity with created order and 201 status
     * @throws com.cts.exception.ResourceNotFoundException if customer doesn't exist
     */
    @PostMapping
    public ResponseEntity<OrderResponseDto> create(@Valid @RequestBody OrderRequestDto dto) {
        log.info("Create order request: {}", dto);
        OrderResponseDto created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Retrieves all orders.
     * 
     * @return list of all orders with customer details
     */
    @GetMapping
    public List<OrderResponseDto> all() {
        log.info("GET /api/orders - Fetching all orders");
        return service.findAll();
    }

    /**
     * Retrieves all orders for a specific customer.
     * 
     * @param customerId the unique identifier of the customer
     * @return list of orders for the specified customer
     */
    @GetMapping("/customer/{customerId}")
    public List<OrderResponseDto> byCustomer(@PathVariable Long customerId) {
        log.info("GET /api/orders/customer/{} - Fetching orders by customer", customerId);
        return service.findByCustomerId(customerId);
    }

    /**
     * Retrieves an order by its ID.
     * 
     * @param orderId the unique identifier of the order
     * @return the order with customer details
     * @throws com.cts.exception.ResourceNotFoundException if order doesn't exist
     */
    @GetMapping("/{orderId}")
    public OrderResponseDto get(@PathVariable Long orderId) {
        log.info("GET /api/orders/{} - Fetching order", orderId);
        return service.getById(orderId);
    }

    /**
     * Updates an existing order.
     * <p>
     * CustomerId, items, and totalAmount can be updated. Order status is not modified.
     * </p>
     * 
     * @param orderId the unique identifier of the order to update
     * @param dto the order request with updated information
     * @return the updated order with customer details
     * @throws com.cts.exception.ResourceNotFoundException if order doesn't exist
     */
    @PutMapping("/{orderId}")
    public OrderResponseDto update(@PathVariable Long orderId,
                                   @Valid @RequestBody OrderRequestDto dto) {
        log.info("Update order orderId={} with {}", orderId, dto);
        return service.update(orderId, dto);
    }

    /**
     * Deletes an order by its ID.
     * 
     * @param orderId the unique identifier of the order to delete
     * @return ResponseEntity with 204 No Content status
     * @throws com.cts.exception.ResourceNotFoundException if order doesn't exist
     */
    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> delete(@PathVariable Long orderId) {
        service.delete(orderId);
        log.info("Deleted order orderId={}", orderId);
        return ResponseEntity.noContent().build();
    }
}
