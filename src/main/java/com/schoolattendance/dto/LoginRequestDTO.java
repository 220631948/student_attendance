package com.schoolattendance.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO for authentication requests (login).
 * SOLID Principle: Single Responsibility (SRP) - transfers credentials for auth only.
 */
public class LoginRequestDTO {
    @NotBlank(message = "Username is mandatory")
    private String username;

    @NotBlank(message = "Password is mandatory")
    private String password;

    public LoginRequestDTO() {}

    private LoginRequestDTO(Builder builder) {
        this.username = builder.username;
        this.password = builder.password;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public static class Builder {
        private String username;
        private String password;

        public Builder setUsername(String username) {
            this.username = username;
            return this;
        }

        public Builder setPassword(String password) {
            this.password = password;
            return this;
        }

        public LoginRequestDTO build() {
            return new LoginRequestDTO(this);
        }
    }
}
