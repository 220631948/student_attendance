package com.schoolattendance.service;

import com.schoolattendance.domain.Scholar;
import com.schoolattendance.repository.ScholarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service for Scholar management.
 */
@Service
public class ScholarService {
    private final ScholarRepository repository;

    @Autowired
    public ScholarService(ScholarRepository repository) {
        this.repository = repository;
    }

    public Scholar save(Scholar scholar) {
        return repository.save(scholar);
    }

    public Optional<Scholar> findByCemisNumber(String cemisNumber) {
        return repository.findById(cemisNumber);
    }

    public List<Scholar> findAll() {
        return repository.findAll();
    }

    public void deleteByCemisNumber(String cemisNumber) {
        repository.deleteById(cemisNumber);
    }
}
