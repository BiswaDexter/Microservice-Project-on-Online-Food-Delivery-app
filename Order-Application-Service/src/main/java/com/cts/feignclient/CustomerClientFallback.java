package com.cts.feignclient;

import com.cts.dto.CustomerDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Fallback implementation for CustomerClient.
 * <p>
 * Provides default responses when the Customer-Application-Service is unavailable.
 * Used by Resilience4j Circuit Breaker to handle failures gracefully.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-11
 */
@Slf4j
@Component
public class CustomerClientFallback implements CustomerClient {

    /**
     * Fallback method for getCustomer when Customer service is unavailable.
     * 
     * @param id the customer ID that was requested
     * @return a default CustomerDto with unavailable message
     */
    @Override
    public CustomerDto getCustomer(Long id) {
        log.warn("Circuit Breaker activated: Customer service unavailable for customer ID: {}", id);
        return CustomerDto.builder()
                .customerId(id)
                .name("Customer Service Unavailable")
                .email("N/A")
                .phone("N/A")
                .address("N/A")
                .build();
    }
}
