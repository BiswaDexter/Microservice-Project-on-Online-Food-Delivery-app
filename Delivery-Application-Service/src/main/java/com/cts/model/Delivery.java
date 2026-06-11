package com.cts.model;

import java.time.LocalDateTime;

import com.cts.model.enums.DeliveryStatus;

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
 * Entity class representing a Delivery in the system.
 * <p>
 * Maps to the "deliveries" table in the database. Stores delivery information
 * including order reference, delivery address, status, and assignment timestamp.
 * </p>
 * 
 * <h3>Database Mapping:</h3>
 * <ul>
 *   <li>Table: deliveries</li>
 *   <li>Primary Key: deliveryId (auto-generated)</li>
 *   <li>Status stored as String (EnumType.STRING)</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Entity
@Table(name = "deliveries")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Delivery {

    /** Unique identifier for the delivery. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deliveryId;

    /** Reference to the order being delivered. */
    private Long orderId;

    /** Delivery destination address. */
    private String deliveryAddress;

    /** Current status of the delivery (ASSIGNED, IN_TRANSIT, DELIVERED, CANCELLED). */
    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;

    /** Timestamp when the delivery was assigned. */
    private LocalDateTime assignedAt;
}

