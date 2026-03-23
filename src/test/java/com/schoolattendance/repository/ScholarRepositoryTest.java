package com.schoolattendance.repository;

import com.schoolattendance.domain.Scholar;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
public class ScholarRepositoryTest {

    @Autowired
    private ScholarRepository scholarRepository;

    @Test
    void saveAndRetrieveScholar_Success() {
        Scholar scholar = new Scholar.Builder()
                .setCemisNumber("CEMIS001")
                .setFirstName("John")
                .setLastName("Doe")
                .setGrade("Grade 10")
                .setEmail("john.doe@school.com")
                .build();

        scholarRepository.saveAndFlush(scholar);
        Scholar retrieved = scholarRepository.findById("CEMIS001").orElse(null);

        assertNotNull(retrieved);
        assertEquals(scholar.getCemisNumber(), retrieved.getCemisNumber());
        assertEquals(scholar.getFirstName(), retrieved.getFirstName());
        assertEquals(scholar.getLastName(), retrieved.getLastName());
        assertEquals(scholar.getGrade(), retrieved.getGrade());
        assertEquals(scholar.getEmail(), retrieved.getEmail());
    }
}
