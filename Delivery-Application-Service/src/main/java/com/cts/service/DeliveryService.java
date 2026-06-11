package com.cts.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.cts.dto.CustomerDto;
import com.cts.dto.DeliveryRequestDto;
import com.cts.dto.DeliveryResponseDto;
import com.cts.dto.OrderDto;
import com.cts.exception.ResourceNotFoundException;
import com.cts.feignclient.CustomerClient;
import com.cts.feignclient.OrderClient;
import com.cts.model.Delivery;
import com.cts.model.enums.DeliveryStatus;
import com.cts.repository.DeliveryRepository;
import java.util.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Service class for managing Delivery business logic.
 * <p>
 * Provides methods for CRUD operations on deliveries with integration
 * to Order-Application-Service and Customer-Application-Service via Feign clients.
 * </p>
 * 
 * <h3>Features:</h3>
 * <ul>
 *   <li>Order validation via Feign client before delivery creation</li>
 *   <li>Customer data enrichment for delivery responses</li>
 *   <li>Automatic delivery status initialization to ASSIGNED</li>
 *   <li>Automatic timestamp generation for delivery assignment</li>
 *   <li>Comprehensive logging for all operations</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DeliveryService {
 
    private final DeliveryRepository repo;
    private final OrderClient orderClient;
    private final CustomerClient customerClient;
 
    /**
     * Creates a new delivery for an order.
     * <p>
     * Validates that the order exists and fetches customer info from the order.
     * </p>
     * 
     * @param dto the delivery request containing orderId and deliveryAddress
     * @return the created delivery with customer details
     * @throws ResourceNotFoundException if the order doesn't exist
     */
    public DeliveryResponseDto create(DeliveryRequestDto dto) {
        log.info("Creating delivery for orderId={}", dto.getOrderId());
        
        // Validate order and get customer info
        OrderDto order = orderClient.getOrder(dto.getOrderId());
        if (order == null) {
            log.warn("Order not found: orderId={}", dto.getOrderId());
            throw new ResourceNotFoundException("Order not found: " + dto.getOrderId());
        }
        log.debug("Order validated: orderId={}", order.getOrderId());
        
        // Get customer from order response
        CustomerDto customer = order.getCustomer();
 
        Delivery delivery = Delivery.builder()
                .orderId(dto.getOrderId())
                .deliveryAddress(dto.getDeliveryAddress())
                .status(DeliveryStatus.ASSIGNED)
                .assignedAt(LocalDateTime.now())
                .build();
 
        Delivery saved = repo.save(delivery);
        log.info("Delivery created: deliveryId={}, orderId={}", saved.getDeliveryId(), saved.getOrderId());
 
        return toDto(saved, customer);
    }
 
    /**
     * Retrieves a delivery by its ID.
     * 
     * @param id the delivery ID
     * @return the delivery with customer details
     * @throws ResourceNotFoundException if delivery doesn't exist
     */
    public DeliveryResponseDto getById(Long id) {
        log.debug("Fetching delivery by id={}", id);
        Delivery delivery = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found: " + id));
        CustomerDto customer = fetchCustomerFromOrder(delivery.getOrderId());
        return toDto(delivery, customer);
    }
 
    /**
     * Retrieves all deliveries with customer details.
     * 
     * @return list of all deliveries
     */
    public List<DeliveryResponseDto> getAll() {
        log.debug("Fetching all deliveries");
        List<DeliveryResponseDto> deliveries = repo.findAll()
                .stream()
                .map(d -> toDto(d, fetchCustomerFromOrder(d.getOrderId())))
                .toList();
        log.info("Retrieved {} deliveries", deliveries.size());
        return deliveries;
    }
 
    /**
     * Updates the status of a delivery.
     * 
     * @param id the delivery ID
     * @param status the new status
     * @return the updated delivery with customer details
     * @throws ResourceNotFoundException if delivery doesn't exist
     */
    public DeliveryResponseDto updateStatus(Long id, DeliveryStatus status) {
        log.info("Updating delivery status: id={}, status={}", id, status);
        Delivery delivery = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found: " + id));
 
        delivery.setStatus(status);
        Delivery updated = repo.save(delivery);
 
        log.info("Delivery status updated: deliveryId={}, status={}", id, status);
        CustomerDto customer = fetchCustomerFromOrder(updated.getOrderId());
        return toDto(updated, customer);
    }
 
    /**
     * Deletes a delivery by its ID.
     * 
     * @param id the delivery ID to delete
     * @throws ResourceNotFoundException if delivery doesn't exist
     */
    public void delete(Long id) {
        log.info("Deleting delivery: id={}", id);
        Delivery delivery = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found: " + id));
        repo.delete(delivery);
        log.info("Delivery deleted: deliveryId={}", id);
    }
    
    /**
     * Fetches customer information from the order.
     * 
     * @param orderId the order ID
     * @return the customer details or null if not found
     */
    private CustomerDto fetchCustomerFromOrder(Long orderId) {
        log.debug("Fetching customer from order: orderId={}", orderId);
        try {
            OrderDto order = orderClient.getOrder(orderId);
            if (order != null && order.getCustomer() != null) {
                log.debug("Customer fetched: customerId={}", order.getCustomer().getCustomerId());
                return order.getCustomer();
            }
        } catch (Exception e) {
            log.warn("Could not fetch customer from order: orderId={}, error={}", orderId, e.getMessage());
        }
        return null;
    }
    
    /**
     * Fetches customer information directly from Customer-Application-Service.
     * <p>
     * Used as a fallback when order doesn't contain customer info.
     * This method is kept for potential future use in fallback scenarios.
     * </p>
     * 
     * @param customerId the customer ID
     * @return the customer details or null if not found
     */
    @SuppressWarnings("unused")
    private CustomerDto fetchCustomerDirect(Long customerId) {
        if (customerId == null) {
            return null;
        }
        log.debug("Fetching customer directly: customerId={}", customerId);
        try {
            CustomerDto customer = customerClient.getCustomer(customerId);
            log.debug("Customer fetched: customerId={}, name={}", customerId, customer.getName());
            return customer;
        } catch (Exception e) {
            log.warn("Could not fetch customer: customerId={}, error={}", customerId, e.getMessage());
            return null;
        }
    }
 
    /**
     * Converts a Delivery entity to DeliveryResponseDto with customer details.
     * 
     * @param d the Delivery entity
     * @param customer the customer details (may be null)
     * @return the populated DeliveryResponseDto
     */
    private DeliveryResponseDto toDto(Delivery d, CustomerDto customer) {
        return DeliveryResponseDto.builder()
                .deliveryId(d.getDeliveryId())
                .orderId(d.getOrderId())
                .customer(customer)
                .deliveryAddress(d.getDeliveryAddress())
                .status(d.getStatus())
                .assignedAt(d.getAssignedAt())
                .build();
    }
}