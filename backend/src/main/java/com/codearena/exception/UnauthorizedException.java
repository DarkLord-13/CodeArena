package com.codearena.exception;

/**
 * UnauthorizedException is thrown when a user attempts to perform an unauthorized action.
 * Maps to HTTP 401/403 response depending on context.
 */
public class UnauthorizedException extends RuntimeException {
    
    public UnauthorizedException(String message) {
        super(message);
    }
    
    public UnauthorizedException(String message, Throwable cause) {
        super(message, cause);
    }
}

