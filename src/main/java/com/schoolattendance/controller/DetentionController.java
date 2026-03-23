package com.schoolattendance.controller;

import com.schoolattendance.service.DetentionService;
import com.schoolattendance.service.ScholarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.schoolattendance.exception.EntityNotFoundException;
import org.springframework.validation.annotation.Validated;

/**
 * REST Controller for Detention management.
 * Design Pattern: Facade Pattern (via Service layer).
 * SOLID Principle: Single Responsibility (SRP).
 */
@RestController
@RequestMapping("/api/detentions")
@Validated
public class DetentionController {
    private final DetentionService detentionService;
    private final ScholarService scholarService;

    @Autowired
    public DetentionController(DetentionService detentionService, ScholarService scholarService) {
        this.detentionService = detentionService;
        this.scholarService = scholarService;
    }

    @PostMapping("/process/{cemisNumber}")
    public ResponseEntity<String> processDetention(@PathVariable String cemisNumber) {
        return scholarService.findByCemisNumber(cemisNumber)
                .map(scholar -> {
                    boolean eligible = detentionService.processScholarDetention(scholar);
                    return eligible 
                        ? new ResponseEntity<>("Detention assigned", HttpStatus.CREATED)
                        : new ResponseEntity<>("Not eligible for detention", HttpStatus.OK);
                })
                .orElseThrow(() -> new EntityNotFoundException("Scholar with CEMIS number " + cemisNumber + " not found"));
    }
}
