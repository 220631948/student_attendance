package com.schoolattendance.dto;

import com.schoolattendance.domain.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO for user registration requests.
 * SOLID Principle: Single Responsibility (SRP) - transfers registration data only.
 */
public class RegisterRequestDTO {
    @NotBlank(message = "Username is mandatory")
    @Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
    private String username;

    @NotBlank(message = "Password is mandatory")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    private Role role;

    public RegisterRequestDTO() {}

    private RegisterRequestDTO(Builder builder) {
        this.username = builder.username;
        this.password = builder.password;
        this.role = builder.role;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public static class Builder {
        private String username;
        private String password;
        private Role role;

        public Builder setUsername(String username) {
            this.username = username;
            return this;
        }

        public Builder setPassword(String password) {
            this.password = password;
            return this;
        }

        public Builder setRole(Role role) {
            this.role = role;
            return this;
        }

        public RegisterRequestDTO build() {
            return new RegisterRequestDTO(this);
        }
    }
}
