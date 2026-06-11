package com.cts.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

/**
 * Data Transfer Object for order creation and update requests.
 * <p>
 * Contains the customer ID, restaurant ID, items ordered, and total amount required to create or update an order.
 * Includes validation annotations to ensure data integrity.
 * </p>
 * 
 * <h3>Validation Rules:</h3>
 * <ul>
 *   <li>customerId - Must not be null</li>
 *   <li>restaurantId - Must not be null</li>
 *   <li>items - Must not be blank</li>
 *   <li>totalAmount - Must not be null and must be positive</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Data
public class OrderRequestDto {

	/**
	 * The unique identifier of the customer placing the order.
	 * Must reference an existing customer in Customer-Application-Service.
	 */
	@NotNull
	private Long customerId;

	/**
	 * The unique identifier of the restaurant fulfilling the order.
	 * Must reference an existing restaurant in Restaurant-Application-Service.
	 */
	@NotNull
	private Long restaurantId;

	/**
	 * Items ordered by the customer.
	 * Comma-separated list of item names/descriptions.
	 * Example: "Margherita Pizza x2, Chicken Biryani x1, Coke x3"
	 */
	@NotBlank(message = "Items cannot be empty")
	private String items;

	/**
	 * The total amount of the order.
	 * Must be a positive value.
	 */
	@NotNull
	@Positive
	private Double totalAmount;

}
