package com.schoolattendance.security;

import com.schoolattendance.service.ScholarService;
import com.schoolattendance.service.ScholarServiceImpl;
import com.schoolattendance.service.AttendanceService;
import com.schoolattendance.service.AttendanceServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.context.ContextConfiguration;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ContextConfiguration(classes = {PreAuthorizeUnitTest.TestSecurityConfig.class, ScholarServiceImpl.class, AttendanceServiceImpl.class})
public class PreAuthorizeUnitTest {

    @Autowired
    private ScholarService scholarService;

    @Autowired
    private AttendanceService attendanceService;

    @MockBean
    private com.schoolattendance.repository.ScholarRepository scholarRepository;

    @MockBean
    private com.schoolattendance.repository.AttendanceRepository attendanceRepository;

    @MockBean
    private com.schoolattendance.strategy.AttendanceStrategy attendanceStrategy;

    @Configuration
    @EnableMethodSecurity(prePostEnabled = true)
    static class TestSecurityConfig {
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void testScholarServiceDeleteRequiresAdmin() {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("teacher", "password",
                        Collections.singletonList(new SimpleGrantedAuthority("ROLE_TEACHER")))
        );

        assertThrows(AccessDeniedException.class, () -> {
            scholarService.deleteByCemisNumber("CEMIS001");
        });
    }

    @Test
    void testAttendanceServiceDeleteRequiresAdmin() {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("teacher", "password",
                        Collections.singletonList(new SimpleGrantedAuthority("ROLE_TEACHER")))
        );

        assertThrows(AccessDeniedException.class, () -> {
            attendanceService.deleteAttendance("ATT001");
        });
    }
}
