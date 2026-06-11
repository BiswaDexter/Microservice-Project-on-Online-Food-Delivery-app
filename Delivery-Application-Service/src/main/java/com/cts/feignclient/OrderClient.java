package com.cts.feignclient;

import com.cts.dto.OrderDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign Client for communicating with Order-Application-Service.
 * <p>
 * Uses Eureka service discovery to locate the Order service.
 * Provides order validation and data retrieval for delivery creation.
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
     * @param orderId the order ID
     * @return the order details including customer information
     * @throws feign.FeignException if the order is not found or service is unavailable
     */
    @GetMapping("/api/orders/{orderId}")
    OrderDto getOrder(@PathVariable("orderId") Long orderId);
}
