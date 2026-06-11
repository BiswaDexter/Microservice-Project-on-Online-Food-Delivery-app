package com.cts.feignclient;

import com.cts.dto.CustomerDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign Client for communicating with Customer-Application-Service.
 * <p>
 * Uses Eureka service discovery to locate the Customer service.
 * Provides customer data retrieval for delivery address information.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@FeignClient(name = "Customer-Application-Service")
public interface CustomerClient {

    /**
     * Retrieves a customer by their ID.
     * <p>
     * Maps to GET /api/customers/{customerId} endpoint on Customer-Application-Service.
     * </p>
     * 
     * @param customerId the customer ID
     * @return the customer details including address
     * @throws feign.FeignException if the customer is not found or service is unavailable
     */
    @GetMapping("/api/customers/{customerId}")
    CustomerDto getCustomer(@PathVariable("customerId") Long customerId);
}
