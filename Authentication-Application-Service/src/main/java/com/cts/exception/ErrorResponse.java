package com.cts.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Standard error response structure for API errors.
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    /** Timestamp when the error occurred. */
    private LocalDateTime timestamp;

    /** HTTP status code. */
    private int status;

    /** Error type/category. */
    private String error;

    /** Detailed error message. */
    private String message;

    /** Request path that caused the error. */
    private String path;
}
