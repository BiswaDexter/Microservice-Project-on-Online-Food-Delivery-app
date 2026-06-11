package com.cts.exception;

/**
 * Exception thrown when a user already exists during registration.
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String message) {
        super(message);
    }
}
