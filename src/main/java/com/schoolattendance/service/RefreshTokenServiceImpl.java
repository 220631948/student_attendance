package com.schoolattendance.service;

import com.schoolattendance.domain.RefreshToken;
import com.schoolattendance.domain.User;
import com.schoolattendance.exception.TokenExpiredException;
import com.schoolattendance.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

/**
 * Service implementation for RefreshToken management.
 * SOLID Principle: Single Responsibility (SRP) - handles refresh token business logic.
 * SOLID Principle: Dependency Inversion (DIP) - depends on abstractions.
 */
@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {

    @Value("${app.jwt.refresh-expiration-ms:604800000}")
    private long refreshExpirationMs;

    private final RefreshTokenRepository refreshTokenRepository;

    @Autowired
    public RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }

    @Override
    @Transactional
    public RefreshToken createRefreshToken(User user) {
        // One active refresh token per user (delete previous on create as per Phase 2 requirement)
        refreshTokenRepository.deleteByUser(user);

        RefreshToken refreshToken = new RefreshToken.Builder()
                .setUser(user)
                .setToken(UUID.randomUUID().toString())
                .setExpiresAt(Instant.now().plusMillis(refreshExpirationMs))
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    @Override
    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    @Override
    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.isExpired()) {
            refreshTokenRepository.delete(token);
            throw new TokenExpiredException("Refresh token was expired. Please make a new signin request");
        }
        return token;
    }

    @Override
    @Transactional
    public void deleteByUser(User user) {
        refreshTokenRepository.deleteByUser(user);
    }
}
