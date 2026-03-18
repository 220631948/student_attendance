package com.schoolattendance.mapper;

import com.schoolattendance.domain.Scholar;
import com.schoolattendance.dto.ScholarDTO;
import org.springframework.stereotype.Component;

/**
 * Mapper for Scholar entity and DTO.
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
        return new Scholar.Builder()
                .setCemisNumber(scholarDTO.getCemisNumber())
                .setFirstName(scholarDTO.getFirstName())
                .setLastName(scholarDTO.getLastName())
                .setGrade(scholarDTO.getGrade())
                .setEmail(scholarDTO.getEmail())
                .setPhoto(scholarDTO.getPhoto())
                .build();
    }
}
