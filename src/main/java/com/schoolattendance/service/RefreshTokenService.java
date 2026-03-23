package com.schoolattendance.service;

import com.schoolattendance.domain.RefreshToken;
import com.schoolattendance.domain.User;

import java.util.Optional;

/**
 * Service interface for RefreshToken lifecycle management.
 * SOLID Principle: Interface Segregation (ISP) - specific to RefreshToken.
 */
public interface RefreshTokenService {
    RefreshToken createRefreshToken(User user);
    Optional<RefreshToken> findByToken(String token);
    RefreshToken verifyExpiration(RefreshToken token);
    void deleteByUser(User user);
}
