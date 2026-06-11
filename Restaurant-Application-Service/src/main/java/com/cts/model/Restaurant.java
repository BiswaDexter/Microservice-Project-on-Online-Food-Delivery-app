package com.cts.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity class representing a Restaurant in the system.
 * <p>
 * Maps to the "restaurants" table in the database. Stores restaurant information
 * including name, location, cuisine type, rating, and availability status.
 * </p>
 * 
 * <h3>Database Mapping:</h3>
 * <ul>
 *   <li>Table: restaurants</li>
 *   <li>Primary Key: restaurantId (auto-generated)</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Entity
@Table(name = "restaurants")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Restaurant {

    /** Unique identifier for the restaurant. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long restaurantId;

    /** Name of the restaurant. */
    @Column(nullable = false)
    private String name;

    /** Physical location/address of the restaurant. */
    private String location;

    /** Type of cuisine served (e.g., Italian, Indian, Chinese). */
    private String cuisine;

    /** Average customer rating (0.0 to 5.0). */
    private Double rating;

    /** Whether the restaurant is currently open for orders. */
    private Boolean isOpen;
}