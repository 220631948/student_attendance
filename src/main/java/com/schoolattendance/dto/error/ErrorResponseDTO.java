package com.schoolattendance.dto.error;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for consistent API error responses.
 * SOLID Principle: Single Responsibility (SRP) - transfers error details.
 * Design Pattern: Builder Pattern - used for construction.
 */
public class ErrorResponseDTO {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    private List<FieldErrorDTO> fieldErrors;

    private ErrorResponseDTO(Builder builder) {
        this.timestamp = builder.timestamp;
        this.status = builder.status;
        this.error = builder.error;
        this.message = builder.message;
        this.path = builder.path;
        this.fieldErrors = builder.fieldErrors;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
    public String getError() { return error; }
    public String getMessage() { return message; }
    public String getPath() { return path; }
    public List<FieldErrorDTO> getFieldErrors() { return fieldErrors; }

    public ErrorResponseDTO() { } // Added for Jackson deserialization

    public static class Builder {
        private LocalDateTime timestamp = LocalDateTime.now();
        private int status;
        private String error;
        private String message;
        private String path;
        private List<FieldErrorDTO> fieldErrors;

        public Builder setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }
        public Builder setStatus(int status) { this.status = status; return this; }
        public Builder setError(String error) { this.error = error; return this; }
        public Builder setMessage(String message) { this.message = message; return this; }
        public Builder setPath(String path) { this.path = path; return this; }
        public Builder setFieldErrors(List<FieldErrorDTO> fieldErrors) { this.fieldErrors = fieldErrors; return this; }
        public ErrorResponseDTO build() { return new ErrorResponseDTO(this); }
    }
}
