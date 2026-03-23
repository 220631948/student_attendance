package com.schoolattendance.auth;

import com.schoolattendance.domain.RefreshToken;
import com.schoolattendance.domain.User;
import com.schoolattendance.dto.AuthResponseDTO;
import com.schoolattendance.dto.LoginRequestDTO;
import com.schoolattendance.dto.RegisterRequestDTO;
import com.schoolattendance.dto.TokenRefreshRequestDTO;
import com.schoolattendance.exception.InvalidCredentialsException;
import com.schoolattendance.exception.UsernameAlreadyExistsException;
import com.schoolattendance.factory.UserFactory;
import com.schoolattendance.repository.UserRepository;
import com.schoolattendance.security.JwtService;
import com.schoolattendance.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Service implementation for authentication logic.
 * SOLID Principle: Single Responsibility (SRP) - handles auth business processes.
 */
@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    @Autowired
    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, RefreshTokenService refreshTokenService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
    }

    @Override
    public AuthResponseDTO register(RegisterRequestDTO request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new UsernameAlreadyExistsException("Username '" + request.getUsername() + "' is already taken");
        }

        User user = UserFactory.createUser(request.getUsername(), request.getPassword(), request.getRole(), passwordEncoder);
        userRepository.save(user);

        String token = jwtService.generateToken(user);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);
        return new AuthResponseDTO.Builder()
                .setToken(token)
                .setRefreshToken(refreshToken.getToken())
                .setUsername(user.getUsername())
                .setRole(user.getRole().name())
                .build();
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid username or password");
        }

        String token = jwtService.generateToken(user);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);
        return new AuthResponseDTO.Builder()
                .setToken(token)
                .setRefreshToken(refreshToken.getToken())
                .setUsername(user.getUsername())
                .setRole(user.getRole().name())
                .build();
    }

    @Override
    public AuthResponseDTO refreshToken(TokenRefreshRequestDTO request) {
        return refreshTokenService.findByToken(request.getRefreshToken())
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshToken::getUser)
                .map(user -> {
                    String accessToken = jwtService.generateToken(user);
                    // Rotate refresh token (Phase 2 requirement: delete previous on create)
                    RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(user);
                    return new AuthResponseDTO.Builder()
                            .setToken(accessToken)
                            .setRefreshToken(newRefreshToken.getToken())
                            .setUsername(user.getUsername())
                            .setRole(user.getRole().name())
                            .build();
                })
                .orElseThrow(() -> new InvalidCredentialsException("Refresh token is not in database!"));
    }

    @Override
    public void logout(String username) {
        userRepository.findByUsername(username)
                .ifPresent(refreshTokenService::deleteByUser);
    }
}
