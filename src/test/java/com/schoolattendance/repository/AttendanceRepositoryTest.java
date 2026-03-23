package com.schoolattendance.repository;

import com.schoolattendance.domain.Attendance;
import com.schoolattendance.domain.AttendanceStatus;
import com.schoolattendance.domain.Scholar;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
public class AttendanceRepositoryTest {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private ScholarRepository scholarRepository;

    @Test
    void saveAndRetrieveAttendance_Success() {
        Scholar scholar = new Scholar.Builder()
                .setCemisNumber("CEMIS002")
                .setFirstName("Jane")
                .setLastName("Doe")
                .setGrade("Grade 11")
                .setEmail("jane.doe@school.com")
                .build();
        scholarRepository.save(scholar);

        LocalDate date = LocalDate.now();
        Attendance attendance = new Attendance.Builder()
                .setAttendanceId("ATT001")
                .setScholar(scholar)
                .setAttendanceDate(date)
                .setTime(LocalTime.now())
                .setStatus(AttendanceStatus.PRESENT)
                .build();

        attendanceRepository.save(attendance);

        List<Attendance> results = attendanceRepository.findByAttendanceDate(date);
        assertFalse(results.isEmpty());
        assertEquals("ATT001", results.get(0).getAttendanceId());
    }
}
