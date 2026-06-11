package com.cts.dto;

import java.time.LocalDateTime;

import com.cts.model.enums.DeliveryStatus;

import lombok.Builder;
import lombok.Data;

/**
 * Data Transfer Object for delivery responses.
 * <p>
 * Contains delivery information along with enriched customer details
 * fetched from the Customer-Application-Service.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Data
@Builder
public class DeliveryResponseDto {
    
    /** The unique identifier of the delivery. */
    private Long deliveryId;
    
    /** The order ID this delivery is for. */
    private Long orderId;
    
    /** The customer details for delivery. */
    private CustomerDto customer;
    
    /** The delivery address. */
    private String deliveryAddress;
    
    /** The current status of the delivery. */
    private DeliveryStatus status;
    
    /** The timestamp when the delivery was assigned. */
    private LocalDateTime assignedAt;
}
