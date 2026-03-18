package com.schoolattendance.facade;

import com.schoolattendance.domain.Detention;
import com.schoolattendance.domain.Scholar;
import com.schoolattendance.repository.DetentionRepository;
import com.schoolattendance.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Facade for complex detention management logic.
 * SOLID Principle: Single Responsibility (SRP) - provides a simple interface for detention business processes.
 * Design Pattern: Facade Pattern - simplifies interaction between multiple components.
 */
@Component
public class DetentionFacade {
    private final AttendanceService attendanceService;
    private final DetentionRepository detentionRepository;

    @Autowired
    public DetentionFacade(AttendanceService attendanceService, DetentionRepository detentionRepository) {
        this.attendanceService = attendanceService;
        this.detentionRepository = detentionRepository;
    }

    public boolean processDetentionEligibility(Scholar scholar) {
        double attendancePercentage = attendanceService.calculateScholarAttendance(scholar);
        if (attendancePercentage < 75.0) {
            assignDetention(scholar, "Attendance below 75% (" + attendancePercentage + "%)");
            return true;
        }
        return false;
    }

    private void assignDetention(Scholar scholar, String reason) {
        // Detention still uses a UUID for ID as per previous structure, but manually provided.
        Detention detention = new Detention.Builder()
                .setId(UUID.randomUUID().toString())
                .setScholar(scholar)
                .setReason(reason)
                .setDate(LocalDate.now())
                .setCompleted(false)
                .build();
        detentionRepository.save(detention);
    }
}
