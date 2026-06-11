package com.cts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for receiving order information from Order-Application-Service.
 * <p>
 * Used by PaymentService to validate orders before processing payments.
 * Matches the OrderResponseDto structure from Order-Application-Service.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {

    /** The unique identifier of the order. */
    private Long orderId;


    /** Items ordered by the customer. */
    private String items;

    /** The total amount of the order. */
    private Double totalAmount;

    /** The current status of the order. */
    private String status;

    /** The timestamp when the order was created. */
    private LocalDateTime createdAt;
}
