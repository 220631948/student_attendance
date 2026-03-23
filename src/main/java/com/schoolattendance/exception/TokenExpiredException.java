package com.schoolattendance.exception;

/**
 * Exception thrown when a refresh token has expired.
 */
public class TokenExpiredException extends RuntimeException {
    public TokenExpiredException(String message) {
        super(message);
    }
}
