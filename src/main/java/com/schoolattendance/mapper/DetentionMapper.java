package com.schoolattendance.mapper;

import com.schoolattendance.domain.Detention;
import com.schoolattendance.domain.Scholar;
import com.schoolattendance.dto.DetentionDTO;
import com.schoolattendance.factory.DetentionFactory;
import com.schoolattendance.service.ScholarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Mapper for Detention entity and DTO.
 * SOLID Principle: Single Responsibility (SRP).
 */
@Component
public class DetentionMapper {
    private final ScholarService scholarService;

    @Autowired
    public DetentionMapper(ScholarService scholarService) {
        this.scholarService = scholarService;
    }

    public DetentionDTO toDTO(Detention detention) {
        if (detention == null) return null;
        return new DetentionDTO.Builder()
                .setId(detention.getId())
                .setScholarCemisNumber(detention.getScholar() != null ? detention.getScholar().getCemisNumber() : null)
                .setReason(detention.getReason())
                .setDate(detention.getDate())
                .setCompleted(detention.isCompleted())
                .build();
    }

    public Detention toEntity(DetentionDTO dto) {
        if (dto == null) return null;
        Scholar scholar = null;
        if (dto.getScholarCemisNumber() != null) {
            scholar = scholarService.findByCemisNumber(dto.getScholarCemisNumber()).orElse(null);
        }
        
        // Using factory for validated creation
        return DetentionFactory.createDetention(scholar, dto.getReason());
    }
}
