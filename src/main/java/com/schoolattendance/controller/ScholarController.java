package com.schoolattendance.controller;

import com.schoolattendance.domain.Scholar;
import com.schoolattendance.factory.ScholarFactory;
import com.schoolattendance.dto.ScholarDTO;
import com.schoolattendance.mapper.ScholarMapper;
import com.schoolattendance.service.ScholarService;
import com.schoolattendance.exception.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;

import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;

/**
 * REST Controller for Scholar management.
 */
@RestController
@RequestMapping("/api/scholars")
@Validated
public class ScholarController {
    private final ScholarService service;
    private final ScholarMapper mapper;

    @Autowired
    public ScholarController(ScholarService service, ScholarMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping("/all")
    public List<ScholarDTO> getAllScholars(Authentication authentication) {
        List<Scholar> scholars = service.findAll();
        
        if (authentication != null && authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_TEACHER"))) {
            String username = authentication.getName();
            if (username != null && username.startsWith("teacher")) {
                String gradeNum = username.replace("teacher", "");
                String allowedGrade = "Grade " + gradeNum;
                scholars = scholars.stream()
                        .filter(s -> allowedGrade.equals(s.getGrade()))
                        .collect(Collectors.toList());
            }
        }

        return scholars.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @PostMapping("/create")
    public ResponseEntity<ScholarDTO> createScholar(@Valid @RequestBody ScholarDTO scholarDTO) {
        Scholar scholar = mapper.toEntity(scholarDTO);
        Scholar saved = service.save(scholar);
        return new ResponseEntity<>(mapper.toDTO(saved), HttpStatus.CREATED);
    }

    @PutMapping("/update/{cemisNumber}")
    public ResponseEntity<ScholarDTO> updateScholar(@PathVariable String cemisNumber, @Valid @RequestBody ScholarDTO scholarDTO) {
        if (!service.findByCemisNumber(cemisNumber).isPresent()) {
            throw new EntityNotFoundException("Scholar with CEMIS number " + cemisNumber + " not found");
        }
        Scholar scholar = mapper.toEntity(scholarDTO);
        Scholar saved = service.save(scholar);
        return new ResponseEntity<>(mapper.toDTO(saved), HttpStatus.OK);
    }

    @GetMapping("/read/{cemisNumber}")
    public ResponseEntity<ScholarDTO> readScholar(@PathVariable String cemisNumber) {
        return service.findByCemisNumber(cemisNumber)
                .map(scholar -> new ResponseEntity<>(mapper.toDTO(scholar), HttpStatus.OK))
                .orElseThrow(() -> new EntityNotFoundException("Scholar with CEMIS number " + cemisNumber + " not found"));
    }

    @GetMapping("/count")
    public int getScholarCount() {
        return service.count();
    }

    @DeleteMapping("/delete/{cemisNumber}")
    public ResponseEntity<Void> deleteScholar(@PathVariable String cemisNumber) {
        service.deleteByCemisNumber(cemisNumber);
        return ResponseEntity.ok().build();
    }
}
