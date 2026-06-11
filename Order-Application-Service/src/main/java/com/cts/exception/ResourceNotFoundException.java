package com.cts.exception;

/**
 * Exception thrown when a requested resource cannot be found.
 * <p>
 * This is a runtime exception used to indicate that an entity
 * (such as an Order or Customer) with the specified identifier
 * does not exist in the system.
 * </p>
 * 
 * <h3>Usage:</h3>
 * <pre>
 * if (order == null) {
 *     throw new ResourceNotFoundException("Order not found: " + orderId);
 * }
 * </pre>
 * 
 * <p>
 * When thrown from a controller or service layer, this exception is
 * caught by {@link GlobalExceptionHandler} and converted to a 404 Not Found
 * HTTP response.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 * @see GlobalExceptionHandler#handleNotFound
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructs a new ResourceNotFoundException with the specified message.
     * 
     * @param message the detail message describing which resource was not found
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
