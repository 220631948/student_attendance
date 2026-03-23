package com.schoolattendance.facade;

import com.schoolattendance.domain.Scholar;
import com.schoolattendance.service.AttendanceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
public class DetentionFacadeIntegrationTest {

    @Autowired
    private DetentionFacade detentionFacade;

    @Autowired
    private AttendanceService attendanceService;

    @Test
    void contextLoads() {
        assertNotNull(detentionFacade);
    }
    
    // Additional integration tests could go here, 
    // but the primary requirement is a @SpringBootTest for the facade.
}
