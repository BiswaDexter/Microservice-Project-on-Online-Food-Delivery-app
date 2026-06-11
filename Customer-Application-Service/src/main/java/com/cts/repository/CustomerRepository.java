package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cts.model.Customer;

/**
 * Repository interface for Customer entity database operations.
 * <p>
 * Extends JpaRepository to provide standard CRUD operations and
 * custom query methods for Customer entities.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    /**
     * Checks if a customer with the given email already exists.
     * 
     * @param email the email address to check
     * @return true if a customer with this email exists, false otherwise
     */
    boolean existsByEmail(String email);

}
