package com.schoolattendance.repository;

import com.schoolattendance.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for User persistence.
 * SOLID Principle: Interface Segregation (ISP) - specific to User.
 * Design Pattern: Repository Pattern - abstracts database access.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
}
