package com.schoolattendance.dto;

/**
 * DTO for authentication responses (JWT tokens).
 * SOLID Principle: Single Responsibility (SRP) - transfers auth result only.
 * Design Pattern: Builder Pattern - used for response construction.
 */
public class AuthResponseDTO {
    private String token;
    private String refreshToken;
    private String username;
    private String role;

    public AuthResponseDTO() {}

    private AuthResponseDTO(Builder builder) {
        this.token = builder.token;
        this.refreshToken = builder.refreshToken;
        this.username = builder.username;
        this.role = builder.role;
    }

    public String getToken() { return token; }
    public String getRefreshToken() { return refreshToken; }
    public String getUsername() { return username; }
    public String getRole() { return role; }

    public static class Builder {
        private String token;
        private String refreshToken;
        private String username;
        private String role;

        public Builder setToken(String token) {
            this.token = token;
            return this;
        }

        public Builder setRefreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
            return this;
        }

        public Builder setUsername(String username) {
            this.username = username;
            return this;
        }

        public Builder setRole(String role) {
            this.role = role;
            return this;
        }

        public AuthResponseDTO build() {
            return new AuthResponseDTO(this);
        }
    }
}
