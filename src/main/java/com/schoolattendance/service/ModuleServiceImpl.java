package com.schoolattendance.service;

import com.schoolattendance.domain.Module;
import com.schoolattendance.repository.ModuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service implementation for Module management.
 * SOLID Principle: Dependency Inversion (DIP) - depends on ModuleRepository interface.
 * SOLID Principle: Single Responsibility (SRP) - handles module business logic.
 */
@Service
public class ModuleServiceImpl implements ModuleService {
    private final ModuleRepository repository;

    @Autowired
    public ModuleServiceImpl(ModuleRepository repository) {
        this.repository = repository;
    }

    @Override
    public Module save(Module module) {
        return repository.save(module);
    }

    @Override
    public Optional<Module> findByModuleCode(String moduleCode) {
        return repository.findById(moduleCode);
    }

    @Override
    public List<Module> findAll() {
        return repository.findAll();
    }

    @Override
    public void deleteByModuleCode(String moduleCode) {
        repository.deleteById(moduleCode);
    }
}
