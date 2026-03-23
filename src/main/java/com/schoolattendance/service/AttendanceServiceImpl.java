package com.schoolattendance.service;

import com.schoolattendance.domain.Attendance;
import com.schoolattendance.domain.Scholar;
import com.schoolattendance.repository.AttendanceRepository;
import com.schoolattendance.strategy.AttendanceStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Service class for Attendance business logic.
 * SOLID Principle: Dependency Inversion (DIP) - depends on AttendanceRepository and AttendanceStrategy interfaces.
 * SOLID Principle: Single Responsibility (SRP) - handles attendance-related business logic.
 */
@Service
public class AttendanceServiceImpl implements AttendanceService {
    private final AttendanceRepository repository;
    private final AttendanceStrategy strategy;

    @Autowired
    public AttendanceServiceImpl(AttendanceRepository repository, AttendanceStrategy strategy) {
        this.repository = repository;
        this.strategy = strategy;
    }

    @Override
    public double calculateScholarAttendance(Scholar scholar) {
        List<Attendance> attendanceList = repository.findByScholar(scholar);
        return strategy.calculate(attendanceList);
    }

    @Override
    public List<Attendance> getAllAttendance() {
        return repository.findAll();
    }

    @Override
    public List<Attendance> getAttendancesByDate(LocalDate date) {
        return repository.findByAttendanceDate(date);
    }

    @Override
    public Attendance save(Attendance attendance) {
        return repository.save(attendance);
    }

    @Override
    public List<Attendance> saveAll(List<Attendance> attendances) {
        return repository.saveAll(attendances);
    }

    @Override
    public void deleteAttendance(String attendanceId) {
        repository.deleteById(attendanceId);
    }
}
