package com.schoolattendance.service;

import com.schoolattendance.domain.Attendance;
import com.schoolattendance.domain.Scholar;
import com.schoolattendance.repository.AttendanceRepository;
import com.schoolattendance.strategy.AttendanceStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for Attendance business logic.
 * SOLID Principle: Dependency Inversion (DIP) - depends on AttendanceRepository and AttendanceStrategy interfaces.
 * SOLID Principle: Single Responsibility (SRP) - handles attendance-related business logic.
 */
@Service
public class AttendanceService {
    private final AttendanceRepository repository;
    private final AttendanceStrategy strategy;

    @Autowired
    public AttendanceService(AttendanceRepository repository, AttendanceStrategy strategy) {
        this.repository = repository;
        this.strategy = strategy;
    }

    public double calculateScholarAttendance(Scholar scholar) {
        List<Attendance> attendanceList = repository.findByScholar(scholar);
        return strategy.calculate(attendanceList);
    }

    public List<Attendance> getAllAttendance() {
        return repository.findAll();
    }

    public Attendance save(Attendance attendance) {
        return repository.save(attendance);
    }
}
