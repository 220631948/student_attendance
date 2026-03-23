package com.schoolattendance.service;

import com.schoolattendance.domain.Scholar;
import com.schoolattendance.facade.DetentionFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service implementation for Detention management.
 * Design Pattern: Facade Pattern - uses DetentionFacade to simplify complex detention logic.
 * SOLID Principle: Dependency Inversion (DIP) - depends on DetentionFacade component and DetentionService interface.
 */
@Service
public class DetentionServiceImpl implements DetentionService {
    private final DetentionFacade detentionFacade;

    @Autowired
    public DetentionServiceImpl(DetentionFacade detentionFacade) {
        this.detentionFacade = detentionFacade;
    }

    @Override
    public boolean processScholarDetention(Scholar scholar) {
        return detentionFacade.processDetentionEligibility(scholar);
    }
}
