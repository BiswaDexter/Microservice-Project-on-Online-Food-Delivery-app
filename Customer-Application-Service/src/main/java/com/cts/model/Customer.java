package com.cts.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * JPA Entity representing a Customer in the database.
 * <p>
 * This entity maps to the 'customers' table and stores customer information
 * including personal details and contact information.
 * </p>
 * 
 * <h3>Database Constraints:</h3>
 * <ul>
 *   <li>Primary Key: customerId (auto-generated)</li>
 *   <li>Unique Constraint: email</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Entity
@Table(name="customers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
   
	/** Unique identifier for the customer (auto-generated) */
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long customerId;
	
	/** Customer's full name */
	private String name;
	
	/** Customer's email address (must be unique) */
	@Column(unique = true)
	private String email;
	
	/** Customer's phone number */
	private String phone;
	
	/** Customer's physical address */
	private String address;
}
