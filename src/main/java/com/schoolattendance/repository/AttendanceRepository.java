package com.schoolattendance.repository;

import com.schoolattendance.domain.Attendance;
import com.schoolattendance.domain.Scholar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for Attendance entity.
 * Design Pattern: Repository Pattern - abstracts the underlying data access mechanism.
 * SOLID Principle: Interface Segregation (ISP) - this interface is specific to Attendance entity.
 */
@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, String> {
    List<Attendance> findByScholar(Scholar scholar);
    List<Attendance> findByAttendanceDate(LocalDate attendanceDate);
}
