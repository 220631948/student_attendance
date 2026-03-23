package com.schoolattendance.service;

import com.schoolattendance.domain.Attendance;
import com.schoolattendance.domain.Scholar;
import org.springframework.security.access.prepost.PreAuthorize;
import java.time.LocalDate;
import java.util.List;

/**
 * Interface for Attendance management (DIP).
 */
public interface AttendanceService {
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    double calculateScholarAttendance(Scholar scholar);

    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    List<Attendance> getAllAttendance();

    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    List<Attendance> getAttendancesByDate(LocalDate date);

    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    Attendance save(Attendance attendance);

    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    List<Attendance> saveAll(List<Attendance> attendances);

    @PreAuthorize("hasRole('ADMIN')")
    void deleteAttendance(String attendanceId);
}
