package com.schoolattendance.controller;

import com.schoolattendance.dto.ScholarDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration test used to seed the database via REST endpoints.
 */
@SpringBootTest
@AutoConfigureMockMvc
public class SeederControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void seedInitialData() throws Exception {
        // Sample Student 1
        ScholarDTO student1 = new ScholarDTO();
        student1.setCemisNumber("CEMIS001");
        student1.setFirstName("Thabo");
        student1.setLastName("Mbeki");
        student1.setGrade("Grade 7");
        student1.setEmail("thabo.m@primary.edu.za");

        mockMvc.perform(post("/api/scholars/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(student1)))
                .andExpect(status().isCreated());

        // Sample Student 2
        ScholarDTO student2 = new ScholarDTO();
        student2.setCemisNumber("CEMIS002");
        student2.setFirstName("Sarah");
        student2.setLastName("Jacobson");
        student2.setGrade("Grade 4");
        student2.setEmail("s.jacobson@primary.edu.za");

        mockMvc.perform(post("/api/scholars/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(student2)))
                .andExpect(status().isCreated());

        System.out.println("[DEBUG_LOG] Database seeded successfully via ScholarController endpoints.");
    }
}
