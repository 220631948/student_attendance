package com.schoolattendance.controller;

import com.schoolattendance.domain.Module;
import com.schoolattendance.dto.ModuleDTO;
import com.schoolattendance.mapper.ModuleMapper;
import com.schoolattendance.service.ModuleService;
import com.schoolattendance.exception.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;

/**
 * REST Controller for Module management.
 * SOLID Principle: Single Responsibility (SRP) - purpose is web interface for Module.
 * Architecture: Controller -> Service -> Repository -> Domain.
 * Rule: NEVER expose entities in controllers (use DTOs).
 */
@RestController
@RequestMapping("/api/modules")
@Validated
public class ModuleController {
    private final ModuleService service;
    private final ModuleMapper mapper;

    @Autowired
    public ModuleController(ModuleService service, ModuleMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping("/create")
    public ResponseEntity<ModuleDTO> create(@Valid @RequestBody ModuleDTO moduleDTO) {
        Module module = mapper.toEntity(moduleDTO);
        Module saved = service.save(module);
        return new ResponseEntity<>(mapper.toDTO(saved), HttpStatus.CREATED);
    }

    @GetMapping("/read/{moduleCode}")
    public ResponseEntity<ModuleDTO> read(@PathVariable String moduleCode) {
        return service.findByModuleCode(moduleCode)
                .map(module -> new ResponseEntity<>(mapper.toDTO(module), HttpStatus.OK))
                .orElseThrow(() -> new EntityNotFoundException("Module with code " + moduleCode + " not found"));
    }

    @GetMapping("/all")
    public List<ModuleDTO> getAll() {
        return service.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/delete/{moduleCode}")
    public ResponseEntity<Void> delete(@PathVariable String moduleCode) {
        service.deleteByModuleCode(moduleCode);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
