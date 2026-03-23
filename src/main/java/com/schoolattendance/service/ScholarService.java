package com.schoolattendance.service;

import com.schoolattendance.domain.Scholar;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;
import java.util.Optional;

/**
 * Interface for Scholar management (DIP).
 */
public interface ScholarService {
    @PreAuthorize("hasRole('ADMIN')")
    Scholar save(Scholar scholar);

    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    Optional<Scholar> findByCemisNumber(String cemisNumber);

    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    List<Scholar> findAll();

    @PreAuthorize("hasRole('ADMIN')")
    void deleteByCemisNumber(String cemisNumber);

    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    int count();
}
