package com.cts.service;

import com.cts.dto.CustomerDto;
import com.cts.dto.OrderRequestDto;
import com.cts.dto.OrderResponseDto;
import com.cts.dto.RestaurantDto;
import com.cts.exception.ResourceNotFoundException;
import com.cts.feignclient.CustomerClient;
import com.cts.feignclient.RestaurantClient;
import com.cts.model.Order;
import com.cts.model.enums.OrderStatus;
import com.cts.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service class for managing Order business logic.
 * <p>
 * Provides methods for CRUD operations on orders with integration
 * to the Customer-Application-Service and Restaurant-Application-Service 
 * via Feign clients for validation and data enrichment.
 * </p>
 * 
 * <h3>Features:</h3>
 * <ul>
 *   <li>Customer validation via Feign client before order creation</li>
 *   <li>Restaurant validation via Feign client before order creation</li>
 *   <li>Automatic order status initialization to CREATED</li>
 *   <li>Automatic timestamp generation for order creation</li>
 *   <li>Transactional support for write operations</li>
 *   <li>Response enrichment with customer and restaurant details</li>
 *   <li>Comprehensive logging for all operations and Feign calls</li>
 * </ul>
 * 
 * <h3>Logging:</h3>
 * <ul>
 *   <li>INFO level - Successful CRUD operations with key details</li>
 *   <li>DEBUG level - Detailed operation tracing and Feign client calls</li>
 *   <li>WARN level - Not found scenarios and Feign client failures</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

	private final OrderRepository repo;
	private final CustomerClient customerClient;
	private final RestaurantClient restaurantClient;

	/**
	 * Generates a not found error message for the given order ID.
	 * 
	 * @param id the order ID that was not found
	 * @return formatted error message
	 */
	private String notFoundMsg(Long id) {
		return "Order not found: " + id;
	}

	/**
	 * Creates a new order.
	 * <p>
	 * Validates that the customer and restaurant exist via Feign client calls before creating the order.
	 * Sets the order status to CREATED and records the current timestamp.
	 * </p>
	 * 
	 * @param dto the order request containing customerId, restaurantId, items, and totalAmount
	 * @return the created order with customer and restaurant details
	 * @throws ResourceNotFoundException if the customer or restaurant doesn't exist
	 */
	@Transactional
	public OrderResponseDto create(OrderRequestDto dto) {
		log.info("Creating order for customerId={}, restaurantId={}, items={}, totalAmount={}", 
				dto.getCustomerId(), dto.getRestaurantId(), dto.getItems(), dto.getTotalAmount());
		
		// Validate customer
		CustomerDto customer = customerClient.getCustomer(dto.getCustomerId());
		if (customer == null) {
			log.warn("Customer not found: customerId={}", dto.getCustomerId());
			throw new ResourceNotFoundException("Customer not found: " + dto.getCustomerId());
		}
		log.debug("Customer validated: {}", customer.getEmail());
		
		// Validate restaurant
		RestaurantDto restaurant = restaurantClient.getRestaurant(dto.getRestaurantId());
		if (restaurant == null) {
			log.warn("Restaurant not found: restaurantId={}", dto.getRestaurantId());
			throw new ResourceNotFoundException("Restaurant not found: " + dto.getRestaurantId());
		}
		log.debug("Restaurant validated: {}", restaurant.getName());
		
		Order order = Order.builder()
				.customerId(dto.getCustomerId())
				.restaurantId(dto.getRestaurantId())
				.items(dto.getItems())
				.totalAmount(dto.getTotalAmount())
				.status(OrderStatus.CREATED)
				.createdAt(LocalDateTime.now())
				.build();

		Order saved = repo.save(order);
		log.info("Order created: orderId={}, customerId={}, restaurantId={}, items={}, status={}", 
				saved.getOrderId(), saved.getCustomerId(), saved.getRestaurantId(), saved.getItems(), saved.getStatus());
		return toResponse(saved, customer, restaurant);
	}

	/**
	 * Retrieves all orders with customer and restaurant details.
	 * <p>
	 * Fetches customer and restaurant information for each order via Feign clients.
	 * </p>
	 * 
	 * @return list of all orders with enriched customer and restaurant data
	 */
	public List<OrderResponseDto> findAll() {
		log.debug("Fetching all orders");
		List<OrderResponseDto> orders = repo.findAll().stream()
				.map(order -> toResponse(order, fetchCustomer(order.getCustomerId()), fetchRestaurant(order.getRestaurantId())))
				.toList();
		log.info("Retrieved {} orders", orders.size());
		return orders;
	}

	/**
	 * Retrieves an order by its ID.
	 * 
	 * @param orderId the unique identifier of the order
	 * @return the order with customer and restaurant details
	 * @throws ResourceNotFoundException if order doesn't exist
	 */
	public OrderResponseDto getById(Long orderId) {
		log.debug("Fetching order by orderId={}", orderId);
		Order order = repo.findById(orderId).orElseThrow(() -> {
			log.warn("Order not found: orderId={}", orderId);
			return new ResourceNotFoundException(notFoundMsg(orderId));
		});
		return toResponse(order, fetchCustomer(order.getCustomerId()), fetchRestaurant(order.getRestaurantId()));
	}

	/**
	 * Updates an existing order.
	 * <p>
	 * Only non-null fields in the request DTO will be updated.
	 * Order status and creation timestamp are not modified.
	 * </p>
	 * 
	 * @param orderId the unique identifier of the order to update
	 * @param dto the order request with updated values
	 * @return the updated order with customer and restaurant details
	 * @throws ResourceNotFoundException if order doesn't exist
	 */
	@Transactional
	public OrderResponseDto update(Long orderId, OrderRequestDto dto) {
		log.info("Updating order: orderId={}", orderId);
		Order existing = repo.findById(orderId).orElseThrow(() -> {
			log.warn("Order not found for update: orderId={}", orderId);
			return new ResourceNotFoundException(notFoundMsg(orderId));
		});

		if (dto.getCustomerId() != null) {
			existing.setCustomerId(dto.getCustomerId());
		}
		if (dto.getRestaurantId() != null) {
			existing.setRestaurantId(dto.getRestaurantId());
		}
		if (dto.getItems() != null) {
			existing.setItems(dto.getItems());
		}
		if (dto.getTotalAmount() != null) {
			existing.setTotalAmount(dto.getTotalAmount());
		}

		Order saved = repo.save(existing);
		log.info("Order updated: orderId={}, customerId={}, restaurantId={}, items={}, totalAmount={}", 
				saved.getOrderId(), saved.getCustomerId(), saved.getRestaurantId(), saved.getItems(), saved.getTotalAmount());
		return toResponse(saved, fetchCustomer(saved.getCustomerId()), fetchRestaurant(saved.getRestaurantId()));
	}

	/**
	 * Deletes an order by its ID.
	 * 
	 * @param orderId the unique identifier of the order to delete
	 * @throws ResourceNotFoundException if order doesn't exist
	 */
	@Transactional
	public void delete(Long orderId) {
		log.info("Deleting order: orderId={}", orderId);
		Order existing = repo.findById(orderId).orElseThrow(() -> {
			log.warn("Order not found for deletion: orderId={}", orderId);
			return new ResourceNotFoundException(notFoundMsg(orderId));
		});
		repo.delete(existing);
		log.info("Order deleted: orderId={}", orderId);
	}

	/**
	 * Retrieves all orders for a specific customer.
	 * 
	 * @param customerId the unique identifier of the customer
	 * @return list of orders for the specified customer
	 */
	public List<OrderResponseDto> findByCustomerId(Long customerId) {
		log.debug("Fetching orders for customerId={}", customerId);
		CustomerDto customer = fetchCustomer(customerId);
		List<OrderResponseDto> orders = repo.findByCustomerId(customerId).stream()
				.map(order -> toResponse(order, customer, fetchRestaurant(order.getRestaurantId())))
				.toList();
		log.info("Retrieved {} orders for customerId={}", orders.size(), customerId);
		return orders;
	}

	/**
	 * Fetches customer data from Customer-Application-Service via Feign client.
	 * <p>
	 * Returns null if customer cannot be fetched (service unavailable, customer not found, etc.)
	 * </p>
	 * 
	 * @param customerId the unique identifier of the customer
	 * @return CustomerDto if found, null otherwise
	 */
	private CustomerDto fetchCustomer(Long customerId) {
		log.debug("Fetching customer from Customer-Application-Service: customerId={}", customerId);
		try {
			CustomerDto customer = customerClient.getCustomer(customerId);
			log.debug("Customer fetched successfully: customerId={}, email={}", customerId, customer.getEmail());
			return customer;
		} catch (Exception e) {
			log.warn("Could not fetch customer: customerId={}, error={}", customerId, e.getMessage());
			return null;
		}
	}

	/**
	 * Fetches restaurant data from Restaurant-Application-Service via Feign client.
	 * <p>
	 * Returns null if restaurant cannot be fetched (service unavailable, restaurant not found, etc.)
	 * </p>
	 * 
	 * @param restaurantId the unique identifier of the restaurant
	 * @return RestaurantDto if found, null otherwise
	 */
	private RestaurantDto fetchRestaurant(Long restaurantId) {
		if (restaurantId == null) {
			return null;
		}
		log.debug("Fetching restaurant from Restaurant-Application-Service: restaurantId={}", restaurantId);
		try {
			RestaurantDto restaurant = restaurantClient.getRestaurant(restaurantId);
			log.debug("Restaurant fetched successfully: restaurantId={}, name={}", restaurantId, restaurant.getName());
			return restaurant;
		} catch (Exception e) {
			log.warn("Could not fetch restaurant: restaurantId={}, error={}", restaurantId, e.getMessage());
			return null;
		}
	}

	/**
	 * Converts an Order entity to OrderResponseDto with customer and restaurant details.
	 * 
	 * @param order the Order entity
	 * @param customer the CustomerDto (may be null)
	 * @param restaurant the RestaurantDto (may be null)
	 * @return the populated OrderResponseDto
	 */
	private OrderResponseDto toResponse(Order order, CustomerDto customer, RestaurantDto restaurant) {
		return OrderResponseDto.builder()
				.orderId(order.getOrderId())
				.customer(customer)
				.restaurant(restaurant)
				.items(order.getItems())
				.totalAmount(order.getTotalAmount())
				.status(order.getStatus())
				.createdAt(order.getCreatedAt())
				.build();
	}
}
