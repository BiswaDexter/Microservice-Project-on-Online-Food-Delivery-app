package com.cts.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cts.dto.CustomerDto;
import com.cts.exception.ResourceNotFoundException;
import com.cts.model.Customer;
import com.cts.repository.CustomerRepository;

import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;

/**
 * Service class for managing Customer business logic.
 * <p>
 * This service provides methods for:
 * <ul>
 *   <li>CRUD operations on customers</li>
 *   <li>DTO to Entity conversion and vice versa</li>
 *   <li>Business rule validation (e.g., unique email)</li>
 *   <li>Comprehensive logging for all operations</li>
 * </ul>
 * </p>
 * 
 * <h3>Logging:</h3>
 * <ul>
 *   <li>INFO level - Successful operations (save, delete, retrieve)</li>
 *   <li>DEBUG level - Detailed operation tracing</li>
 *   <li>WARN level - Business rule violations and not found scenarios</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Slf4j
@Service
public class CustomerService {

    private final CustomerRepository repo;

    /**
     * Constructs a CustomerService with the required repository.
     * 
     * @param repo the customer repository for database operations
     */
    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }
    
    /**
     * Saves a customer to the database.
     * <p>
     * For new customers (null ID), validates that the email is not already in use.
     * Logs INFO on success, WARN on duplicate email attempt.
     * </p>
     * 
     * @param c the customer entity to save
     * @return the saved customer with generated ID (if new)
     * @throws IllegalArgumentException if email is already in use for new customers
     */
    @Transactional
    public Customer save(Customer c) {
        // Enforce unique email at service level for new customers
        if (c.getCustomerId() == null && repo.existsByEmail(c.getEmail())) {
            log.warn("Attempted to create customer with duplicate email: {}", c.getEmail());
            throw new IllegalArgumentException("Email already in use: " + c.getEmail());
        }
        Customer saved = repo.save(c);
        log.info("Customer saved: id={}, email={}", saved.getCustomerId(), saved.getEmail());
        return saved;
    }

    /**
     * Converts a Customer entity to a CustomerDto.
     * 
     * @param c the customer entity to convert
     * @return the corresponding CustomerDto
     */
    public CustomerDto toDTO(Customer c) {
        return CustomerDto.builder()
                .customerId(c.getCustomerId())
                .name(c.getName())
                .email(c.getEmail())
                .phone(c.getPhone())
                .address(c.getAddress())
                .build();
    }

    /**
     * Converts a CustomerDto to a Customer entity.
     * 
     * @param dto the customer DTO to convert
     * @return the corresponding Customer entity
     */
    public Customer toModel(CustomerDto dto) {
        return Customer.builder()
                .customerId(dto.getCustomerId())
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .build();
    }

    /**
     * Retrieves a customer by ID or throws an exception if not found.
     * 
     * @param id the unique identifier of the customer
     * @return the customer DTO if found
     * @throws ResourceNotFoundException if customer with given ID doesn't exist
     */
    public CustomerDto getOrThrow(Long id) {
        log.debug("Fetching customer by id={}", id);
        return repo.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> {
                    log.warn("Customer not found: id={}", id);
                    return new ResourceNotFoundException("Customer not found: " + id);
                });
    }

    /**
     * Retrieves all customers from the database.
     * 
     * @return list of all customer entities
     */
    public List<Customer> findAll() {
        log.debug("Fetching all customers");
        List<Customer> customers = repo.findAll();
        log.info("Retrieved {} customers", customers.size());
        return customers;
    }
    
    /**
     * Deletes a customer by their ID.
     * 
     * @param id the unique identifier of the customer to delete
     */
    @Transactional
    public void deleteById(Long id) {
        repo.deleteById(id);
        log.info("Customer deleted id={}", id);
    }

    /**
     * Finds a customer by their ID.
     * 
     * @param id the unique identifier of the customer
     * @return an Optional containing the customer if found, empty otherwise
     */
    public Optional<Customer> findById(Long id) {
        log.debug("Finding customer by id={}", id);
        return repo.findById(id);
    }
}

