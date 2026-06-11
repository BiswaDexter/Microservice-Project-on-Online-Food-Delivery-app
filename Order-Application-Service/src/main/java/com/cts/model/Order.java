package com.cts.model;

import java.time.LocalDateTime;

import com.cts.model.enums.OrderStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity class representing an Order in the system.
 * <p>
 * Maps to the "orders" table in the database. Stores order information
 * including customer reference, restaurant reference, items ordered, total amount, 
 * status, and creation timestamp.
 * </p>
 * 
 * <h3>Database Mapping:</h3>
 * <ul>
 *   <li>Table: orders</li>
 *   <li>Primary Key: orderId (auto-generated)</li>
 *   <li>Status stored as String (EnumType.STRING)</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Entity
@Table(name = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

	/**
	 * Unique identifier for the order.
	 * Auto-generated using IDENTITY strategy.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long orderId;

	/**
	 * Reference to the customer who placed the order.
	 * Links to Customer entity in Customer-Application-Service.
	 */
	private Long customerId;

	/**
	 * Reference to the restaurant fulfilling the order.
	 * Links to Restaurant entity in Restaurant-Application-Service.
	 */
	private Long restaurantId;

	/** The total monetary amount of the order. */
	private Double totalAmount;

	/**
	 * Items ordered by the customer.
	 * Comma-separated list of item names/descriptions.
	 * Example: "Margherita Pizza x2, Chicken Biryani x1, Coke x3"
	 */
	private String items;

	/**
	 * Current status of the order.
	 * Stored as String in the database.
	 * 
	 * @see OrderStatus
	 */
	@Enumerated(EnumType.STRING)
	private OrderStatus status;

	/** Timestamp when the order was created. */
	private LocalDateTime createdAt;
}
