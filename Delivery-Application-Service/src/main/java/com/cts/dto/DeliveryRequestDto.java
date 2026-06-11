package com.cts.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Data Transfer Object for delivery creation requests.
 * <p>
 * Contains the order ID and delivery address required to create a new delivery.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Data
public class DeliveryRequestDto {
    
    /** The order ID this delivery is for. Required. */
    @NotNull
    private Long orderId;
 
    /** The delivery address. Required. */
    @NotBlank
    private String deliveryAddress;
}
