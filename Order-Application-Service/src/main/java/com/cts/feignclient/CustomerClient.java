package com.cts.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.cts.dto.CustomerDto;

/**
 * Feign Client interface for communicating with Customer-Application-Service.
 * <p>
 * Provides declarative REST client functionality for retrieving customer
 * information from the Customer microservice via service discovery.
 * </p>
 * 
 * <h3>Service Discovery:</h3>
 * <p>
 * Uses Eureka service discovery to locate the Customer-Application-Service.
 * The service name must match the spring.application.name of the target service.
 * </p>
 * 
 * <h3>Usage:</h3>
 * <pre>
 * &#64;Autowired
 * private CustomerClient customerClient;
 * 
 * CustomerDto customer = customerClient.getCustomer(1L);
 * </pre>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 * @see org.springframework.cloud.openfeign.FeignClient
 */
@FeignClient(name = "Customer-Application-Service", fallback = CustomerClientFallback.class)
public interface CustomerClient {

	/**
	 * Retrieves a customer by their unique identifier.
	 * <p>
	 * Makes a GET request to the Customer-Application-Service's
	 * /api/customers/{id} endpoint.
	 * </p>
	 * 
	 * @param id the unique identifier of the customer
	 * @return CustomerDto containing customer details
	 * @throws feign.FeignException if the customer service is unavailable or returns an error
	 */
	@GetMapping("/api/customers/{id}")
	CustomerDto getCustomer(@PathVariable Long id);
}
