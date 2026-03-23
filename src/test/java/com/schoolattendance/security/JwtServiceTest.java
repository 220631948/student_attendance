package com.schoolattendance.security;

import com.schoolattendance.domain.Role;
import com.schoolattendance.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private JwtService jwtService;
    private User user;
    private final String secret = "dGhpcy1pcy1hLXZlcnktc2VjdXJlLWJhc2U2NC1lbmNvZGVkLXNlY3JldC1rZXktZm9yLXVzZS1pbi10aGlzLXByb2plY3Q=";

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        ReflectionTestUtils.setField(jwtService, "secretKey", secret);
        ReflectionTestUtils.setField(jwtService, "jwtExpiration", 86400000L);

        user = new User.Builder()
                .setUsername("testuser")
                .setPassword("password")
                .setRole(Role.ADMIN)
                .build();
    }

    @Test
    void generateToken_ProducesNonNullString() {
        String token = jwtService.generateToken(user);
        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    @Test
    void extractUsername_ReturnsCorrectUsername() {
        String token = jwtService.generateToken(user);
        String username = jwtService.extractUsername(token);
        assertEquals("testuser", username);
    }

    @Test
    void isTokenValid_ReturnsTrueForValidToken() {
        String token = jwtService.generateToken(user);
        assertTrue(jwtService.isTokenValid(token, user));
    }

    @Test
    void isTokenValid_ReturnsFalseForDifferentUser() {
        String token = jwtService.generateToken(user);
        User differentUser = new User.Builder()
                .setUsername("otheruser")
                .setRole(Role.ADMIN)
                .build();
        assertFalse(jwtService.isTokenValid(token, differentUser));
    }

    @Test
    void isTokenValid_ReturnsFalseForExpiredToken() throws InterruptedException {
        ReflectionTestUtils.setField(jwtService, "jwtExpiration", 1L);
        String token = jwtService.generateToken(user);
        Thread.sleep(10);
        assertThrows(Exception.class, () -> jwtService.isTokenValid(token, user));
    }
}
