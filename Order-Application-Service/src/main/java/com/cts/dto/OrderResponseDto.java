package com.cts.dto;

import java.time.LocalDateTime;

import com.cts.model.enums.OrderStatus;

import lombok.Builder;
import lombok.Data;

/**
 * Data Transfer Object for order responses.
 * <p>
 * Contains all order information along with enriched customer and restaurant details
 * fetched from their respective microservices.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Data
@Builder
public class OrderResponseDto {

	/** The unique identifier of the order. */
	private Long orderId;

	/** The customer details fetched from Customer-Application-Service. */
	private CustomerDto customer;

	/** The restaurant details fetched from Restaurant-Application-Service. */
	private RestaurantDto restaurant;

	/**
	 * Items ordered by the customer.
	 * Comma-separated list of item names/descriptions.
	 */
	private String items;

	/** The total amount of the order. */
	private Double totalAmount;

	/** The current status of the order (CREATED, PROCESSING, COMPLETED, CANCELLED). */
	private OrderStatus status;

	/** The timestamp when the order was created. */
	private LocalDateTime createdAt;
}
