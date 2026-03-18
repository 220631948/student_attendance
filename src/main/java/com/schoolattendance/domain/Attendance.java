package com.schoolattendance.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import com.schoolattendance.util.Helper;

/**
 * Attendance domain entity representing a scholar's attendance record.
 * SOLID Principle: Single Responsibility (SRP) - this class represents only attendance state and basic validation.
 * Design Pattern: Builder Pattern - used for entity creation with mandatory attribute validation.
 */
@Entity
public class Attendance {
    @Id
    @Column(length = 50)
    private final String attendanceId;

    @ManyToOne
    @JoinColumn(name = "scholar_cemis_number")
    private final Scholar scholar;

    private final LocalDate attendanceDate;
    private final LocalTime time;
    private final String reason;

    @Enumerated(EnumType.STRING)
    private final AttendanceStatus status;

    // JPA requires a no-arg constructor
    protected Attendance() {
        this.attendanceId = null;
        this.scholar = null;
        this.attendanceDate = null;
        this.time = null;
        this.reason = null;
        this.status = null;
    }

    private Attendance(Builder builder) {
        this.attendanceId = builder.attendanceId;
        this.scholar = builder.scholar;
        this.attendanceDate = builder.attendanceDate;
        this.time = builder.time;
        this.reason = builder.reason;
        this.status = builder.status;
    }

    public String getAttendanceId() { return attendanceId; }
    public Scholar getScholar() { return scholar; }
    public LocalDate getAttendanceDate() { return attendanceDate; }
    public LocalTime getTime() { return time; }
    public String getReason() { return reason; }
    public AttendanceStatus getStatus() { return status; }

    @Override
    public String toString() {
        return "Attendance{" +
                "attendanceId='" + attendanceId + '\'' +
                ", scholar=" + (scholar != null ? scholar.getCemisNumber() : null) +
                ", attendanceDate=" + attendanceDate +
                ", time=" + time +
                ", reason='" + reason + '\'' +
                ", status=" + status +
                '}';
    }

    public static class Builder {
        private String attendanceId;
        private Scholar scholar;
        private LocalDate attendanceDate;
        private LocalTime time;
        private String reason;
        private AttendanceStatus status;

        public Builder setAttendanceId(String attendanceId) {
            this.attendanceId = attendanceId;
            return this;
        }

        public Builder setScholar(Scholar scholar) {
            this.scholar = scholar;
            return this;
        }

        public Builder setAttendanceDate(LocalDate attendanceDate) {
            this.attendanceDate = attendanceDate;
            return this;
        }

        public Builder setTime(LocalTime time) {
            this.time = time;
            return this;
        }

        public Builder setReason(String reason) {
            this.reason = reason;
            return this;
        }

        public Builder setStatus(AttendanceStatus status) {
            this.status = status;
            return this;
        }

        public Attendance build() {
            validate();
            return new Attendance(this);
        }

        private void validate() {
            if (Helper.isNullOrEmpty(attendanceId)) {
                throw new IllegalArgumentException("attendanceId is mandatory");
            }
            if (scholar == null) {
                throw new IllegalArgumentException("scholar is mandatory");
            }
            if (attendanceDate == null) {
                throw new IllegalArgumentException("attendanceDate is mandatory");
            }
            if (time == null) {
                throw new IllegalArgumentException("time is mandatory");
            }
            if (status == null) {
                throw new IllegalArgumentException("status is mandatory");
            }
        }

        public Builder copy(Attendance attendance) {
            this.attendanceId = attendance.attendanceId;
            this.scholar = attendance.scholar;
            this.attendanceDate = attendance.attendanceDate;
            this.time = attendance.time;
            this.reason = attendance.reason;
            this.status = attendance.status;
            return this;
        }
    }
}
