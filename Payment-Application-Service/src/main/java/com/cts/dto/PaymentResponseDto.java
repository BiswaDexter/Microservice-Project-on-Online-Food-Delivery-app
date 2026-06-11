package com.cts.dto;

import com.cts.model.enums.*;
import lombok.Builder;
import lombok.Data;
 
import java.time.LocalDateTime;

/**
 * Data Transfer Object for payment responses.
 * <p>
 * Contains payment information returned after CRUD operations.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Data
@Builder
public class PaymentResponseDto {
 
    /** Unique identifier for the payment. */
    private Long paymentId;
    
    /** The order ID this payment is for. */
    private Long orderId;
    
    /** Payment amount. */
    private Double amount;
    
    /** Payment method used (CREDIT_CARD, DEBIT_CARD, UPI, CASH, WALLET). */
    private String paymentMethod;
    
    /** Current payment status (INITIATED, COMPLETED, FAILED, REFUNDED). */
    private PaymentStatus status;
    
    /** Timestamp when the payment was created. */
    private LocalDateTime createdAt;
}