package com.schoolattendance.repository;

import com.schoolattendance.domain.Scholar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Scholar.
 */
@Repository
public interface ScholarRepository extends JpaRepository<Scholar, String> {
    List<Scholar> findByLastName(String lastName);
}
