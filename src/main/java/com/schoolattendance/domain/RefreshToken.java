package com.schoolattendance.domain;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Entity for server-stored, revocable refresh tokens.
 * SOLID Principle: Single Responsibility (SRP) - holds token data and state.
 * Design Pattern: Builder Pattern - used for object construction.
 */
@Entity
@Table(name = "refresh_tokens")
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String token;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    @Column(nullable = false)
    private Instant expiresAt;

    protected RefreshToken() {}

    private RefreshToken(Builder builder) {
        this.id = builder.id;
        this.token = builder.token;
        this.user = builder.user;
        this.expiresAt = builder.expiresAt;
    }

    public Long getId() { return id; }
    public String getToken() { return token; }
    public User getUser() { return user; }
    public Instant getExpiresAt() { return expiresAt; }

    public boolean isExpired() {
        return expiresAt.isBefore(Instant.now());
    }

    public static class Builder {
        private Long id;
        private String token;
        private User user;
        private Instant expiresAt;

        public Builder setId(Long id) { this.id = id; return this; }
        public Builder setToken(String token) { this.token = token; return this; }
        public Builder setUser(User user) { this.user = user; return this; }
        public Builder setExpiresAt(Instant expiresAt) { this.expiresAt = expiresAt; return this; }
        public RefreshToken build() { return new RefreshToken(this); }
    }
}
