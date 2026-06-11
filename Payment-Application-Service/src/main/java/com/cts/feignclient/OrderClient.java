package com.cts.feignclient;

import com.cts.dto.OrderDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign Client for communicating with the Order-Application-Service.
 * <p>
 * Uses Eureka service discovery to locate the Order service instance.
 * Provides order validation and data enrichment for payments.
 * </p>
 * 
 * <h3>Usage:</h3>
 * <p>
 * This client is used to validate that an order exists before
 * processing a payment for that order.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@FeignClient(name = "Order-Application-Service")
public interface OrderClient {

    /**
     * Retrieves an order by its ID.
     * <p>
     * Maps to GET /api/orders/{orderId} endpoint on Order-Application-Service.
     * </p>
     * 
     * @param orderId the unique identifier of the order
     * @return the order details
     * @throws feign.FeignException if the order is not found or service is unavailable
     */
    @GetMapping("/api/orders/{orderId}")
    OrderDto getOrder(@PathVariable("orderId") Long orderId);
}
