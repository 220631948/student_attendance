package com.schoolattendance.dto;

import java.time.LocalDate;

/**
 * DTO for Detention entity.
 * Design Pattern: Builder Pattern.
 */
public class DetentionDTO {
    private String id;
    private String scholarCemisNumber;
    private String reason;
    private LocalDate date;
    private boolean completed;

    private DetentionDTO(Builder builder) {
        this.id = builder.id;
        this.scholarCemisNumber = builder.scholarCemisNumber;
        this.reason = builder.reason;
        this.date = builder.date;
        this.completed = builder.completed;
    }

    public DetentionDTO() {} // For Jackson

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getScholarCemisNumber() { return scholarCemisNumber; }
    public void setScholarCemisNumber(String scholarCemisNumber) { this.scholarCemisNumber = scholarCemisNumber; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public static class Builder {
        private String id;
        private String scholarCemisNumber;
        private String reason;
        private LocalDate date;
        private boolean completed;

        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        public Builder setScholarCemisNumber(String scholarCemisNumber) {
            this.scholarCemisNumber = scholarCemisNumber;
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

        public DetentionDTO build() {
            return new DetentionDTO(this);
        }
    }
}
