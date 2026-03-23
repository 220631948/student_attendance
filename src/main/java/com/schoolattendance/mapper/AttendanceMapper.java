package com.schoolattendance.mapper;

import com.schoolattendance.domain.Attendance;
import com.schoolattendance.domain.Scholar;
import com.schoolattendance.dto.AttendanceDTO;
import com.schoolattendance.factory.AttendanceFactory;
import com.schoolattendance.service.ScholarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Mapper for Attendance entity and DTO.
 * SOLID Principle: Single Responsibility (SRP) - purpose is only data mapping.
 */
@Component
public class AttendanceMapper {
    private final ScholarService scholarService;

    @Autowired
    public AttendanceMapper(ScholarService scholarService) {
        this.scholarService = scholarService;
    }

    public AttendanceDTO toDTO(Attendance attendance) {
        if (attendance == null) return null;
        return new AttendanceDTO.Builder()
                .setAttendanceId(attendance.getAttendanceId())
                .setScholarCemisNumber(attendance.getScholar() != null ? attendance.getScholar().getCemisNumber() : null)
                .setAttendanceDate(attendance.getAttendanceDate())
                .setTime(attendance.getTime())
                .setReason(attendance.getReason())
                .setStatus(attendance.getStatus())
                .build();
    }

    public Attendance toEntity(AttendanceDTO dto) {
        if (dto == null) return null;
        Scholar scholar = null;
        if (dto.getScholarCemisNumber() != null) {
            scholar = scholarService.findByCemisNumber(dto.getScholarCemisNumber()).orElse(null);
        }
        
        String attendanceId = dto.getAttendanceId();
        if (attendanceId == null || attendanceId.trim().isEmpty()) {
            attendanceId = java.util.UUID.randomUUID().toString();
        }
        
        // Use Factory Pattern for validated creation
        return AttendanceFactory.createAttendance(
                attendanceId,
                scholar,
                dto.getAttendanceDate(),
                dto.getTime(),
                dto.getReason(),
                dto.getStatus()
        );
    }
}
