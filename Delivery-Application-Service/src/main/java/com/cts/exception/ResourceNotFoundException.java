package com.cts.exception;

/**
 * Exception thrown when a requested resource is not found.
 * 
 * @author CTS
 * @version 1.0
 */
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ResourceNotFoundException(String message) {
        super(message);
    }
}