package com.cts.model;

import com.cts.model.enums.*;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entity class representing a Payment in the system.
 * <p>
 * Maps to the "payments" table in the database. Stores payment information
 * including order reference, amount, payment method, status, and creation timestamp.
 * </p>
 * 
 * <h3>Database Mapping:</h3>
 * <ul>
 *   <li>Table: payments</li>
 *   <li>Primary Key: paymentId (auto-generated)</li>
 *   <li>Status stored as String (EnumType.STRING)</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Entity
@Table(name = "payments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    /** Unique identifier for the payment. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    /** Reference to the order this payment is for. */
    private Long orderId;

    /** Payment amount. */
    private Double amount;

    /** Payment method used (e.g., CREDIT_CARD, DEBIT_CARD, UPI, CASH). */
    private String paymentMethod;

    /** Current status of the payment (INITIATED, COMPLETED, FAILED, REFUNDED). */
    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    /** Timestamp when the payment was created. */
    private LocalDateTime createdAt;
}
