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
public class ScholarServiceImpl implements ScholarService {
    private final ScholarRepository repository;

    @Autowired
    public ScholarServiceImpl(ScholarRepository repository) {
        this.repository = repository;
    }

    @Override
    public Scholar save(Scholar scholar) {
        return repository.save(scholar);
    }

    @Override
    public Optional<Scholar> findByCemisNumber(String cemisNumber) {
        return repository.findById(cemisNumber);
    }

    @Override
    public List<Scholar> findAll() {
        return repository.findAll();
    }

    @Override
    public void deleteByCemisNumber(String cemisNumber) {
        repository.deleteById(cemisNumber);
    }

    @Override
    public int count() {
        return (int) repository.count();
    }
}
