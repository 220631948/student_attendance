package com.schoolattendance.repository;

import com.schoolattendance.domain.Detention;
import com.schoolattendance.domain.Scholar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Detention.
 */
@Repository
public interface DetentionRepository extends JpaRepository<Detention, String> {
    List<Detention> findByScholar(Scholar scholar);
}
