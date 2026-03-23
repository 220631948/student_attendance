package com.schoolattendance.service;

import com.schoolattendance.domain.Module;
import java.util.List;
import java.util.Optional;

/**
 * Interface for Module management (DIP).
 */
public interface ModuleService {
    Module save(Module module);
    Optional<Module> findByModuleCode(String moduleCode);
    List<Module> findAll();
    void deleteByModuleCode(String moduleCode);
}
