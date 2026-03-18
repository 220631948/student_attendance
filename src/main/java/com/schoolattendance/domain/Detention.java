package com.schoolattendance.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;

/**
 * Detention domain entity.
 * SOLID Principle: Single Responsibility (SRP).
 * Design Pattern: Builder Pattern.
 */
@Entity
public class Detention {
    @Id
    private final String id;

    @ManyToOne
    @JoinColumn(name = "scholar_cemis_number")
    private final Scholar scholar;

    private final String reason;
    private final LocalDate date;
    private final boolean completed;

    protected Detention() {
        this.id = null;
        this.scholar = null;
        this.reason = null;
        this.date = null;
        this.completed = false;
    }

    private Detention(Builder builder) {
        this.id = builder.id;
        this.scholar = builder.scholar;
        this.reason = builder.reason;
        this.date = builder.date;
        this.completed = builder.completed;
    }

    public String getId() { return id; }
    public Scholar getScholar() { return scholar; }
    public String getReason() { return reason; }
    public LocalDate getDate() { return date; }
    public boolean isCompleted() { return completed; }

    public static class Builder {
        private String id;
        private Scholar scholar;
        private String reason;
        private LocalDate date;
        private boolean completed;

        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        public Builder setScholar(Scholar scholar) {
            this.scholar = scholar;
            return this;
        }

        public Builder setReason(String reason) {
            this.reason = reason;
            return this;
        }

        public Builder setDate(LocalDate date) {
            this.date = date;
            return this;
        }

        public Builder setCompleted(boolean completed) {
            this.completed = completed;
            return this;
        }

        public Detention build() {
            return new Detention(this);
        }

        public Builder copy(Detention detention) {
            this.id = detention.id;
            this.scholar = detention.scholar;
            this.reason = detention.reason;
            this.date = detention.date;
            this.completed = detention.completed;
            return this;
        }
    }
}
