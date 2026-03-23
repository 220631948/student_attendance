package com.schoolattendance.service;

import com.schoolattendance.domain.Attendance;
import com.schoolattendance.domain.Scholar;
import com.schoolattendance.repository.AttendanceRepository;
import com.schoolattendance.strategy.AttendanceStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AttendanceServiceTest {

    @Mock
    private AttendanceRepository repository;

    @Mock
    private AttendanceStrategy strategy;

    @InjectMocks
    private AttendanceServiceImpl service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void calculateScholarAttendance_DelegatesToRepositoryAndStrategy() {
        Scholar scholar = mock(Scholar.class);
        List<Attendance> attendanceList = Collections.emptyList();
        when(repository.findByScholar(scholar)).thenReturn(attendanceList);
        when(strategy.calculate(attendanceList)).thenReturn(85.0);

        double result = service.calculateScholarAttendance(scholar);

        assertEquals(85.0, result);
        verify(repository).findByScholar(scholar);
        verify(strategy).calculate(attendanceList);
    }

    @Test
    void getAttendancesByDate_DelegatesToRepository() {
        LocalDate date = LocalDate.now();
        List<Attendance> attendances = Collections.emptyList();
        when(repository.findByAttendanceDate(date)).thenReturn(attendances);

        List<Attendance> result = service.getAttendancesByDate(date);

        assertEquals(attendances, result);
        verify(repository).findByAttendanceDate(date);
    }
}
