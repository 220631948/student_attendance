package com.schoolattendance.controller;

import com.schoolattendance.domain.Attendance;
import com.schoolattendance.dto.AttendanceDTO;
import com.schoolattendance.mapper.AttendanceMapper;
import com.schoolattendance.service.AttendanceService;
import com.schoolattendance.service.ScholarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.access.AccessDeniedException;

import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;

/**
 * REST Controller for Attendance management.
 * SOLID Principle: Single Responsibility (SRP) - purpose is web interface for Attendance.
 * Architecture: Controller -> Service -> Repository -> Domain.
 * Rule: NEVER expose entities in controllers (use DTOs).
 */
@RestController
@RequestMapping("/api/attendances")
@Validated
public class AttendanceController {
    private final AttendanceService attendanceService;
    private final ScholarService scholarService;
    private final AttendanceMapper attendanceMapper;

    @Autowired
    public AttendanceController(AttendanceService attendanceService, 
                                ScholarService scholarService,
                                AttendanceMapper attendanceMapper) {
        this.attendanceService = attendanceService;
        this.scholarService = scholarService;
        this.attendanceMapper = attendanceMapper;
    }

    @GetMapping("/date")
    public List<AttendanceDTO> getAttendancesByDate(@RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return attendanceService.getAttendancesByDate(date).stream()
                .map(attendanceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @PostMapping("/mark")
    public ResponseEntity<AttendanceDTO> markAttendance(@Valid @RequestBody AttendanceDTO attendanceDTO) {
        Attendance attendance = attendanceMapper.toEntity(attendanceDTO);
        Attendance saved = attendanceService.save(attendance);
        return new ResponseEntity<>(attendanceMapper.toDTO(saved), HttpStatus.CREATED);
    }

    @PostMapping("/batch-mark")
    public ResponseEntity<List<AttendanceDTO>> batchMarkAttendance(@Valid @RequestBody List<AttendanceDTO> attendanceDTOs, Authentication authentication) {
        if (authentication != null && authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_TEACHER"))) {
            String username = authentication.getName();
            if (username != null && username.startsWith("teacher")) {
                String gradeNum = username.replace("teacher", "");
                String allowedGrade = "Grade " + gradeNum;
                
                for (AttendanceDTO dto : attendanceDTOs) {
                    com.schoolattendance.domain.Scholar scholar = scholarService.findByCemisNumber(dto.getScholarCemisNumber())
                            .orElseThrow(() -> new IllegalArgumentException("Scholar not found: " + dto.getScholarCemisNumber()));
                    if (!allowedGrade.equals(scholar.getGrade())) {
                        throw new AccessDeniedException("Access denied. Scholar does not belong to your assigned grade.");
                    }
                }
            }
        }

        List<Attendance> attendances = attendanceDTOs.stream()
                .map(attendanceMapper::toEntity)
                .collect(Collectors.toList());
        List<Attendance> saved = attendanceService.saveAll(attendances);
        return new ResponseEntity<>(saved.stream().map(attendanceMapper::toDTO).collect(Collectors.toList()), HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{attendanceId}")
    public ResponseEntity<Void> deleteAttendance(@PathVariable String attendanceId) {
        attendanceService.deleteAttendance(attendanceId);
        return ResponseEntity.ok().build();
    }
}
