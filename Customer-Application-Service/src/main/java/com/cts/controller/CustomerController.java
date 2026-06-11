package com.cts.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.cts.dto.CustomerDto;
import com.cts.exception.ResourceNotFoundException;
import com.cts.model.Customer;
import com.cts.service.CustomerService;

import jakarta.validation.Valid;

import java.util.List;

/**
 * REST Controller for managing Customer resources.
 * <p>
 * Provides RESTful API endpoints for CRUD operations on customers.
 * All endpoints are prefixed with {@code /api/customers}.
 * </p>
 * 
 * <h3>Available Endpoints:</h3>
 * <ul>
 *   <li>POST /api/customers - Create a new customer</li>
 *   <li>GET /api/customers - Retrieve all customers</li>
 *   <li>GET /api/customers/{id} - Retrieve a customer by ID</li>
 *   <li>PUT /api/customers/{id} - Update an existing customer</li>
 *   <li>DELETE /api/customers/{id} - Delete a customer</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    /**
     * Creates a new customer.
     * 
     * @param dto the customer data transfer object containing customer details
     * @return the created customer DTO with generated ID
     * @throws IllegalArgumentException if email is already in use
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerDto create(@Valid @RequestBody CustomerDto dto) {
        log.info("Create customer request: {}", dto);
        Customer saved = service.save(service.toModel(dto));
        return service.toDTO(saved);
    }

    /**
     * Retrieves all customers.
     * 
     * @return list of all customers as DTOs
     */
    @GetMapping
    public List<CustomerDto> all() {
        log.info("GET /api/customers - Fetching all customers");
        return service.findAll().stream()
                .map(service::toDTO)
                .toList();
    }

    /**
     * Retrieves a customer by their ID.
     * 
     * @param id the unique identifier of the customer
     * @return the customer DTO if found
     * @throws ResourceNotFoundException if customer with given ID doesn't exist
     */
    @GetMapping("/{id}")
    public CustomerDto get(@PathVariable Long id) {
        log.info("GET /api/customers/{} - Fetching customer", id);
        return service.getOrThrow(id);
    }

    /**
     * Updates an existing customer.
     * 
     * @param id the unique identifier of the customer to update
     * @param dto the customer DTO with updated information
     * @return the updated customer DTO
     * @throws ResourceNotFoundException if customer with given ID doesn't exist
     */
    @PutMapping("/{id}")
    public CustomerDto update(@PathVariable Long id, @Valid @RequestBody CustomerDto dto) {
        log.info("PUT /api/customers/{} - Update request: {}", id, dto);
        Customer existing = service.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));

        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setPhone(dto.getPhone());
        existing.setAddress(dto.getAddress());

        Customer saved = service.save(existing);
        log.info("Customer updated: id={}", id);
        return service.toDTO(saved);
    }

    /**
     * Deletes a customer by their ID.
     * 
     * @param id the unique identifier of the customer to delete
     * @throws ResourceNotFoundException if customer with given ID doesn't exist
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        log.info("DELETE /api/customers/{} - Delete request", id);
        service.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
        service.deleteById(id);
    }
}
