package com.schoolattendance.controller;

import com.schoolattendance.dto.AttendanceDTO;
import com.schoolattendance.exception.GlobalExceptionHandler;
import com.schoolattendance.mapper.AttendanceMapper;
import com.schoolattendance.security.JwtService;
import com.schoolattendance.service.AttendanceService;
import com.schoolattendance.service.ScholarService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = AttendanceController.class, excludeAutoConfiguration = {SecurityAutoConfiguration.class, UserDetailsServiceAutoConfiguration.class})
public class AttendanceControllerTest {

    private MockMvc mockMvc;

    @MockBean
    private AttendanceService attendanceService;

    @MockBean
    private ScholarService scholarService;

    @MockBean
    private AttendanceMapper attendanceMapper;

    @MockBean
    private JwtService jwtService;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        mockMvc = org.springframework.test.web.servlet.setup.MockMvcBuilders
                .standaloneSetup(new AttendanceController(attendanceService, scholarService, attendanceMapper))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    @WithMockUser
    void getAttendancesByDate_Returns200() throws Exception {
        when(attendanceService.getAttendancesByDate(any())).thenReturn(Collections.emptyList());
        
        mockMvc.perform(get("/api/attendances/date?date=2026-03-18"))
                .andExpect(status().isOk());
        verify(attendanceService).getAttendancesByDate(LocalDate.of(2026, 3, 18));
    }

    @Test
    @WithMockUser
    void getAttendancesByDate_InvalidDate_Returns400() throws Exception {
        mockMvc.perform(get("/api/attendances/date?date=invalid"))
                .andExpect(status().isBadRequest());
    }
}
