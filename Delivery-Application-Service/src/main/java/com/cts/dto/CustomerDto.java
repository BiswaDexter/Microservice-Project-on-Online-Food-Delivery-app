package com.cts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for receiving customer information from Customer-Application-Service.
 * <p>
 * Used by DeliveryService to fetch customer address details.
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
public class CustomerDto {

    /** The unique identifier of the customer. */
    private Long customerId;

    /** Customer's name. */
    private String name;

    /** Customer's email address. */
    private String email;

    /** Customer's phone number. */
    private String phone;

    /** Customer's address for delivery. */
    private String address;
}
