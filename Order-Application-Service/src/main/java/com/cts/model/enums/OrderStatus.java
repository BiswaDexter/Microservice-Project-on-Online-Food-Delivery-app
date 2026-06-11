package com.cts.model.enums;

/**
 * Enumeration representing the possible statuses of an order.
 * <p>
 * Defines the lifecycle states an order can transition through
 * from creation to completion or cancellation.
 * </p>
 * 
 * <h3>Order Lifecycle:</h3>
 * <ol>
 *   <li>CREATED - Order has been placed</li>
 *   <li>CONFIRMED - Order has been confirmed by the system</li>
 *   <li>PREPARING - Order is being prepared</li>
 *   <li>OUT_FOR_DELIVERY - Order is on the way to customer</li>
 *   <li>DELIVERED - Order has been delivered successfully</li>
 *   <li>CANCELLED - Order has been cancelled</li>
 * </ol>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
public enum OrderStatus {
	/** Order has been placed and is awaiting confirmation. */
	CREATED,

	/** Order has been confirmed and is queued for preparation. */
	CONFIRMED,

	/** Order is currently being prepared. */
	PREPARING,

	/** Order has left the facility and is being delivered. */
	OUT_FOR_DELIVERY,

	/** Order has been successfully delivered to the customer. */
	DELIVERED,

	/** Order has been cancelled and will not be fulfilled. */
	CANCELLED
}
