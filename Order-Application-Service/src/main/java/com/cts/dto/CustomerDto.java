package com.cts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Customer information received from Customer-Application-Service.
 * <p>
 * This DTO mirrors the customer structure from the Customer microservice
 * and is used to enrich order responses with customer details.
 * </p>
 * 
 * <h3>Usage:</h3>
 * <p>
 * Populated via Feign client call to Customer-Application-Service.
 * Embedded in OrderResponseDto to provide complete order information.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 * @see com.cts.feignclient.CustomerClient
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDto {

    /** The unique identifier of the customer. */
    private Long customerId;

    /** The full name of the customer. */
    private String name;

    /** The email address of the customer. */
    private String email;

    /** The phone number of the customer. */
    private String phone;

    /** The delivery address of the customer. */
    private String address;
}
