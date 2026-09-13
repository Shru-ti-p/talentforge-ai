package com.talentforge.application.repository;

import com.talentforge.application.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository
        extends JpaRepository<Application, Long> {

    // Get all applications submitted by one developer
    List<Application> findByDeveloperId(Long developerId);

    // Get all applications for one opportunity
    List<Application> findByOpportunityId(Long opportunityId);

    // Prevent a developer from applying twice
    boolean existsByDeveloperIdAndOpportunityId(
            Long developerId,
            Long opportunityId
    );
}