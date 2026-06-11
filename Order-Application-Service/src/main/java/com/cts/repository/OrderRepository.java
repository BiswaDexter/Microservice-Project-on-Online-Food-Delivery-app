package com.cts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.model.Order;

/**
 * Repository interface for Order entity persistence operations.
 * <p>
 * Extends JpaRepository to provide standard CRUD operations
 * plus custom query methods for order retrieval.
 * </p>
 * 
 * <h3>Inherited Methods:</h3>
 * <ul>
 *   <li>{@code save(Order)} - Save or update an order</li>
 *   <li>{@code findById(Long)} - Find order by ID</li>
 *   <li>{@code findAll()} - Retrieve all orders</li>
 *   <li>{@code delete(Order)} - Delete an order</li>
 *   <li>{@code count()} - Count total orders</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
public interface OrderRepository extends JpaRepository<Order, Long> {

	/**
	 * Finds all orders placed by a specific customer.
	 * <p>
	 * Uses Spring Data JPA query derivation to generate the query
	 * based on method name.
	 * </p>
	 * 
	 * @param customerId the unique identifier of the customer
	 * @return list of orders for the specified customer, empty list if none found
	 */
	List<Order> findByCustomerId(Long customerId);
}
