package com.schoolattendance.factory;

import com.schoolattendance.domain.Role;
import com.schoolattendance.domain.User;
import com.schoolattendance.util.Helper;

import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Factory for validated creation of User entities.
 * Design Pattern: Factory Pattern - centralized object creation.
 */
public class UserFactory {
    public static User createUser(String username, String rawPassword, Role role, PasswordEncoder passwordEncoder) {
        if (Helper.isNullOrEmpty(username)) {
            throw new IllegalArgumentException("Username is mandatory");
        }
        if (Helper.isNullOrEmpty(rawPassword)) {
            throw new IllegalArgumentException("Password is mandatory");
        }
        if (role == null) {
            throw new IllegalArgumentException("Role is mandatory");
        }
        if (passwordEncoder == null) {
            throw new IllegalArgumentException("PasswordEncoder is mandatory");
        }

        return new User.Builder()
                .setUsername(username)
                .setPassword(passwordEncoder.encode(rawPassword))
                .setRole(role)
                .build();
    }
}
