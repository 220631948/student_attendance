package com.schoolattendance.repository;

import com.schoolattendance.domain.RefreshToken;
import com.schoolattendance.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for RefreshToken persistence.
 * SOLID Principle: Interface Segregation (ISP) - specific to RefreshToken.
 * Design Pattern: Repository Pattern - abstracts database access.
 */
@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    void deleteByUser(User user);
}
