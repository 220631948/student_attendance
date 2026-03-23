package com.schoolattendance.mapper;

import com.schoolattendance.domain.Module;
import com.schoolattendance.dto.ModuleDTO;
import com.schoolattendance.factory.ModuleFactory;
import org.springframework.stereotype.Component;

/**
 * Mapper for Module entity and DTO.
 * SOLID Principle: Single Responsibility (SRP) - purpose is data mapping.
 */
@Component
public class ModuleMapper {
    public ModuleDTO toDTO(Module module) {
        if (module == null) return null;
        return new ModuleDTO.Builder()
                .setModuleCode(module.getModuleCode())
                .setModuleName(module.getModuleName())
                .setDescription(module.getDescription())
                .build();
    }

    public Module toEntity(ModuleDTO dto) {
        if (dto == null) return null;
        return ModuleFactory.createModule(
                dto.getModuleCode(),
                dto.getModuleName(),
                dto.getDescription()
        );
    }
}
