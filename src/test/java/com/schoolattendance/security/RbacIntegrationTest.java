package com.schoolattendance.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.schoolattendance.domain.Role;
import com.schoolattendance.domain.User;
import com.schoolattendance.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class RbacIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private com.schoolattendance.repository.ScholarRepository scholarRepository;

    @Autowired
    private com.schoolattendance.repository.AttendanceRepository attendanceRepository;

    private String adminToken;
    private String teacherToken;

    @Autowired
    private com.schoolattendance.repository.DetentionRepository detentionRepository;

    @BeforeEach
    void setUp() {
        attendanceRepository.deleteAllInBatch();
        detentionRepository.deleteAllInBatch();
        scholarRepository.deleteAllInBatch();
        userRepository.deleteAllInBatch();

        // Seed a scholar for attendance tests
        com.schoolattendance.domain.Scholar scholar = new com.schoolattendance.domain.Scholar.Builder()
                .setCemisNumber("CEMIS001")
                .setFirstName("Test")
                .setLastName("Student")
                .setGrade("10")
                .setEmail("test@example.com")
                .build();
        scholarRepository.saveAndFlush(scholar);

        User admin = new User.Builder()
                .setUsername("admin")
                .setPassword("password")
                .setRole(Role.ADMIN)
                .build();
        userRepository.save(admin);
        adminToken = "Bearer " + jwtService.generateToken(admin);

        User teacher = new User.Builder()
                .setUsername("teacher")
                .setPassword("password")
                .setRole(Role.TEACHER)
                .build();
        userRepository.save(teacher);
        teacherToken = "Bearer " + jwtService.generateToken(teacher);
    }

    @Test
    void adminCanDeleteScholar() throws Exception {
        mockMvc.perform(delete("/api/scholars/delete/CEMIS001")
                        .header("Authorization", adminToken))
                .andExpect(status().isOk());
    }

    @Test
    void teacherCannotDeleteScholar() throws Exception {
        mockMvc.perform(delete("/api/scholars/delete/CEMIS001")
                        .header("Authorization", teacherToken))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.status").value(403))
                .andExpect(jsonPath("$.error").value("Forbidden"))
                .andExpect(jsonPath("$.message").value("You do not have permission to perform this action"));
    }

    @Test
    void teacherCanMarkAttendance() throws Exception {
        String json = "{\"attendanceId\":\"ATT001\", \"scholarCemisNumber\":\"CEMIS001\", \"attendanceDate\":\"2026-03-18\", \"time\":\"08:00\", \"status\":\"PRESENT\"}";
        mockMvc.perform(post("/api/attendances/mark")
                        .header("Authorization", teacherToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated());
    }

    @Test
    void adminCanMarkAttendance() throws Exception {
        String json = "{\"attendanceId\":\"ATT002\", \"scholarCemisNumber\":\"CEMIS001\", \"attendanceDate\":\"2026-03-18\", \"time\":\"08:00\", \"status\":\"PRESENT\"}";
        mockMvc.perform(post("/api/attendances/mark")
                        .header("Authorization", adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated());
    }

    @Test
    void unauthenticatedRequest_Returns401() throws Exception {
        mockMvc.perform(get("/api/scholars/all"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.error").value("Unauthorized"));
    }
}
