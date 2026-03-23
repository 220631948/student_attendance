package com.schoolattendance.dto;

import com.schoolattendance.domain.AttendanceStatus;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Data Transfer Object for Attendance.
 * SOLID Principle: Single Responsibility (SRP) - purpose is only data transfer.
 */
public class AttendanceDTO {
    private String attendanceId;
    private String scholarCemisNumber;
    private LocalDate attendanceDate;
    private LocalTime time;
    private String reason;
    private AttendanceStatus status;

    public AttendanceDTO() {}

    private AttendanceDTO(Builder builder) {
        this.attendanceId = builder.attendanceId;
        this.scholarCemisNumber = builder.scholarCemisNumber;
        this.attendanceDate = builder.attendanceDate;
        this.time = builder.time;
        this.reason = builder.reason;
        this.status = builder.status;
    }

    public String getAttendanceId() { return attendanceId; }
    public String getScholarCemisNumber() { return scholarCemisNumber; }
    public LocalDate getAttendanceDate() { return attendanceDate; }
    public LocalTime getTime() { return time; }
    public String getReason() { return reason; }
    public AttendanceStatus getStatus() { return status; }

    public static class Builder {
        private String attendanceId;
        private String scholarCemisNumber;
        private LocalDate attendanceDate;
        private LocalTime time;
        private String reason;
        private AttendanceStatus status;

        public Builder setAttendanceId(String attendanceId) {
            this.attendanceId = attendanceId;
            return this;
        }

        public Builder setScholarCemisNumber(String scholarCemisNumber) {
            this.scholarCemisNumber = scholarCemisNumber;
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

        public AttendanceDTO build() {
            return new AttendanceDTO(this);
        }
    }
}
