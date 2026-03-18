package com.schoolattendance.factory;

import com.schoolattendance.domain.Scholar;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarFactoryTest {

    @Test
    void createScholar_Success() {
        Scholar scholar = ScholarFactory.createScholar("CEMIS001", "John", "Doe", "Grade 10", "john.doe@example.com", null);
        assertNotNull(scholar);
        assertEquals("CEMIS001", scholar.getCemisNumber());
        assertEquals("John", scholar.getFirstName());
        assertEquals("Doe", scholar.getLastName());
        assertEquals("Grade 10", scholar.getGrade());
        assertEquals("john.doe@example.com", scholar.getEmail());
    }

    @Test
    void createScholar_MandatoryId_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                ScholarFactory.createScholar(null, "John", "Doe", "Grade 10", "john.doe@example.com", null)
        );
    }

    @Test
    void createScholar_MandatoryFirstName_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                ScholarFactory.createScholar("CEMIS001", "", "Doe", "Grade 10", "john.doe@example.com", null)
        );
    }

    @Test
    void createScholar_InvalidEmail_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                ScholarFactory.createScholar("CEMIS001", "John", "Doe", "Grade 10", "invalid-email", null)
        );
    }
}
