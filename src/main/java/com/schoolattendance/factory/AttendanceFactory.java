package com.schoolattendance.factory;

import com.schoolattendance.domain.Attendance;
import com.schoolattendance.domain.AttendanceStatus;
import com.schoolattendance.domain.Scholar;
import com.schoolattendance.util.Helper;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Factory for validated creation of Attendance records.
 * SOLID Principle: Single Responsibility (SRP) - this class handles only the creation logic of Attendance.
 * Design Pattern: Factory Pattern - centralized object creation with business rule validation.
 */
public class AttendanceFactory {
    public static Attendance createAttendance(String attendanceId, Scholar scholar, LocalDate attendanceDate, LocalTime time, String reason, AttendanceStatus status) {
        if (Helper.isNullOrEmpty(attendanceId)) {
            throw new IllegalArgumentException("Attendance ID is mandatory");
        }
        if (scholar == null) {
            throw new IllegalArgumentException("Scholar is mandatory");
        }
        if (attendanceDate == null) {
            throw new IllegalArgumentException("Attendance Date is mandatory");
        }
        if (time == null) {
            throw new IllegalArgumentException("Time is mandatory");
        }
        if (status == null) {
            throw new IllegalArgumentException("Attendance Status is mandatory");
        }

        return new Attendance.Builder()
                .setAttendanceId(attendanceId)
                .setScholar(scholar)
                .setAttendanceDate(attendanceDate)
                .setTime(time)
                .setReason(reason)
                .setStatus(status)
                .build();
    }
}
