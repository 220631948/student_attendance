package com.schoolattendance.auth;

import com.schoolattendance.domain.RefreshToken;
import com.schoolattendance.domain.Role;
import com.schoolattendance.domain.User;
import com.schoolattendance.dto.AuthResponseDTO;
import com.schoolattendance.dto.LoginRequestDTO;
import com.schoolattendance.dto.RegisterRequestDTO;
import com.schoolattendance.exception.InvalidCredentialsException;
import com.schoolattendance.exception.UsernameAlreadyExistsException;
import com.schoolattendance.repository.UserRepository;
import com.schoolattendance.security.JwtService;
import com.schoolattendance.service.RefreshTokenService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtService jwtService;
    @Mock
    private RefreshTokenService refreshTokenService;

    private AuthServiceImpl authService;

    @BeforeEach
    void setUp() {
        authService = new AuthServiceImpl(userRepository, passwordEncoder, jwtService, refreshTokenService);
    }

    @Test
    void register_Success() {
        RegisterRequestDTO request = new RegisterRequestDTO.Builder()
                .setUsername("newuser")
                .setPassword("password")
                .setRole(Role.ADMIN)
                .build();

        RefreshToken refreshToken = new RefreshToken.Builder()
                .setToken("refreshToken")
                .build();

        when(userRepository.existsByUsername("newuser")).thenReturn(false);
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");
        when(jwtService.generateToken(any(User.class))).thenReturn("token");
        when(refreshTokenService.createRefreshToken(any(User.class))).thenReturn(refreshToken);

        AuthResponseDTO response = authService.register(request);

        assertNotNull(response);
        assertEquals("token", response.getToken());
        assertEquals("refreshToken", response.getRefreshToken());
        assertEquals("newuser", response.getUsername());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void register_UsernameTaken_ThrowsException() {
        RegisterRequestDTO request = new RegisterRequestDTO.Builder()
                .setUsername("existing")
                .build();

        when(userRepository.existsByUsername("existing")).thenReturn(true);

        assertThrows(UsernameAlreadyExistsException.class, () -> authService.register(request));
    }

    @Test
    void login_Success() {
        LoginRequestDTO request = new LoginRequestDTO.Builder()
                .setUsername("testuser")
                .setPassword("password")
                .build();

        User user = new User.Builder()
                .setUsername("testuser")
                .setPassword("encoded")
                .setRole(Role.ADMIN)
                .build();

        RefreshToken refreshToken = new RefreshToken.Builder()
                .setToken("refreshToken")
                .build();

        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password", "encoded")).thenReturn(true);
        when(jwtService.generateToken(user)).thenReturn("token");
        when(refreshTokenService.createRefreshToken(user)).thenReturn(refreshToken);

        AuthResponseDTO response = authService.login(request);

        assertNotNull(response);
        assertEquals("token", response.getToken());
        assertEquals("refreshToken", response.getRefreshToken());
    }

    @Test
    void login_InvalidPassword_ThrowsException() {
        LoginRequestDTO request = new LoginRequestDTO.Builder()
                .setUsername("testuser")
                .setPassword("wrong")
                .build();

        User user = new User.Builder()
                .setUsername("testuser")
                .setPassword("encoded")
                .build();

        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrong", "encoded")).thenReturn(false);

        assertThrows(InvalidCredentialsException.class, () -> authService.login(request));
    }
}
