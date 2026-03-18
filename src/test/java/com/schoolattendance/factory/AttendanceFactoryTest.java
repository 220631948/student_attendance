package com.schoolattendance.factory;

import com.schoolattendance.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class AttendanceFactoryTest {
    private Scholar scholar;

    @BeforeEach
    void setUp() {
        scholar = ScholarFactory.createScholar("CEMIS001", "John", "Doe", "Grade 10", "john.doe@example.com", null);
    }

    @Test
    void createAttendance_Success() {
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        Attendance attendance = AttendanceFactory.createAttendance("ATT001", scholar, date, time, "Class start", AttendanceStatus.PRESENT);
        assertNotNull(attendance);
        assertEquals("ATT001", attendance.getAttendanceId());
        assertEquals(scholar, attendance.getScholar());
        assertEquals(date, attendance.getAttendanceDate());
        assertEquals(time, attendance.getTime());
        assertEquals("Class start", attendance.getReason());
        assertEquals(AttendanceStatus.PRESENT, attendance.getStatus());
    }

    @Test
    void createAttendance_NullScholar_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                AttendanceFactory.createAttendance("ATT001", null, LocalDate.now(), LocalTime.now(), "Reason", AttendanceStatus.PRESENT)
        );
    }

    @Test
    void createAttendance_NullDate_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                AttendanceFactory.createAttendance("ATT001", scholar, null, LocalTime.now(), "Reason", AttendanceStatus.PRESENT)
        );
    }
}
