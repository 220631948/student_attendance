package com.schoolattendance.factory;

import com.schoolattendance.domain.Detention;
import com.schoolattendance.domain.Scholar;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Factory for validated creation of Detention entities.
 * Design Pattern: Factory Pattern.
 */
public class DetentionFactory {
    public static Detention createDetention(Scholar scholar, String reason) {
        if (scholar == null) {
            throw new IllegalArgumentException("Scholar is mandatory");
        }
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Reason is mandatory");
        }

        return new Detention.Builder()
                .setId(UUID.randomUUID().toString())
                .setScholar(scholar)
                .setReason(reason)
                .setDate(LocalDate.now())
                .setCompleted(false)
                .build();
    }
}
