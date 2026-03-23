package com.schoolattendance.mapper;

import com.schoolattendance.domain.Scholar;
import com.schoolattendance.dto.ScholarDTO;
import com.schoolattendance.factory.ScholarFactory;
import org.springframework.stereotype.Component;

/**
 * Mapper for Scholar entity and DTO.
 * SOLID Principle: Single Responsibility (SRP) - purpose is data mapping.
 */
@Component
public class ScholarMapper {
    public ScholarDTO toDTO(Scholar scholar) {
        if (scholar == null) return null;
        return new ScholarDTO.Builder()
                .setCemisNumber(scholar.getCemisNumber())
                .setFirstName(scholar.getFirstName())
                .setLastName(scholar.getLastName())
                .setGrade(scholar.getGrade())
                .setEmail(scholar.getEmail())
                .setPhoto(scholar.getPhoto())
                .build();
    }

    public Scholar toEntity(ScholarDTO scholarDTO) {
        if (scholarDTO == null) return null;
        
        // Use Factory Pattern for validated creation
        return ScholarFactory.createScholar(
                scholarDTO.getCemisNumber(),
                scholarDTO.getFirstName(),
                scholarDTO.getLastName(),
                scholarDTO.getGrade(),
                scholarDTO.getEmail(),
                scholarDTO.getPhoto()
        );
    }
}
