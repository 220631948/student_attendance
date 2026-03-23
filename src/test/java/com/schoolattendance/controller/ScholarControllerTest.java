package com.schoolattendance.controller;

import com.schoolattendance.dto.ScholarDTO;
import com.schoolattendance.mapper.ScholarMapper;
import com.schoolattendance.service.ScholarService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(value = ScholarController.class, excludeAutoConfiguration = {SecurityAutoConfiguration.class, UserDetailsServiceAutoConfiguration.class})
public class ScholarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ScholarService scholarService;

    @MockBean
    private ScholarMapper scholarMapper;

    @Test
    @WithMockUser
    void getAllScholars_Returns200() throws Exception {
        mockMvc.perform(get("/api/scholars/all"))
                .andExpect(status().isOk());
        verify(scholarService).findAll();
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void createScholar_ValidInput_Returns201() throws Exception {
        String json = "{\"firstName\":\"John\", \"lastName\":\"Doe\", \"grade\":\"10\"}";
        
        mockMvc.perform(post("/api/scholars/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated());
        
        verify(scholarService).save(any());
    }

    @Test
    @WithMockUser
    void getScholarCount_Returns200() throws Exception {
        mockMvc.perform(get("/api/scholars/count"))
                .andExpect(status().isOk());
        verify(scholarService).count();
    }
}
