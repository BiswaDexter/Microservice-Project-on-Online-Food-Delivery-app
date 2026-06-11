package com.cts.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

/**
 * Data Transfer Object for payment creation requests.
 * <p>
 * Contains the order ID, amount, and payment method required to create a new payment.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Data
public class PaymentRequestDto {
 
    /** The order ID this payment is for. Required. */
    @NotNull
    private Long orderId;
 
    /** Payment amount. Must be positive. Required. */
    @NotNull
    @Positive
    private Double amount;
 
    /** Payment method (CREDIT_CARD, DEBIT_CARD, UPI, CASH, WALLET). Required. */
    @NotBlank
    private String paymentMethod;
}
