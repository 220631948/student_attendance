package com.schoolattendance.service;

import com.schoolattendance.domain.Scholar;

/**
 * Interface for Detention management.
 */
public interface DetentionService {
    boolean processScholarDetention(Scholar scholar);
}
