package com.schoolattendance.dto.error;

/**
 * DTO for field-specific validation errors.
 */
public record FieldErrorDTO(String field, String message) {
}
