package com.schoolattendance.factory;

import com.schoolattendance.domain.Scholar;
import com.schoolattendance.util.Helper;

/**
 * Factory for validated creation of Scholar entities.
 * Design Pattern: Factory Pattern - centralized object creation with business rule validation.
 */
public class ScholarFactory {
    public static Scholar createScholar(String cemisNumber, String firstName, String lastName, String grade, String email, byte[] photo) {
        return new Scholar.Builder()
                .setCemisNumber(cemisNumber)
                .setFirstName(firstName)
                .setLastName(lastName)
                .setGrade(grade)
                .setEmail(email)
                .setPhoto(photo)
                .build();
    }
}
