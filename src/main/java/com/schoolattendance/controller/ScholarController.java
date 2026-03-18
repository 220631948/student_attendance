package com.schoolattendance.controller;

import com.schoolattendance.domain.Scholar;
import com.schoolattendance.dto.ScholarDTO;
import com.schoolattendance.mapper.ScholarMapper;
import com.schoolattendance.service.ScholarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Scholar management.
 */
@RestController
@RequestMapping("/api/scholars")
public class ScholarController {
    private final ScholarService service;
    private final ScholarMapper mapper;

    @Autowired
    public ScholarController(ScholarService service, ScholarMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping("/create")
    public ResponseEntity<ScholarDTO> create(@RequestBody ScholarDTO scholarDTO) {
        try {
            Scholar scholar = mapper.toEntity(scholarDTO);
            Scholar saved = service.save(scholar);
            return new ResponseEntity<>(mapper.toDTO(saved), HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/read/{cemisNumber}")
    public ResponseEntity<ScholarDTO> read(@PathVariable String cemisNumber) {
        return service.findByCemisNumber(cemisNumber)
                .map(scholar -> new ResponseEntity<>(mapper.toDTO(scholar), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/all")
    public List<ScholarDTO> getAll() {
        return service.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }
}
