package com.talentforge.opportunity.repository;

import com.talentforge.opportunity.entity.Opportunity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OpportunityRepository
        extends JpaRepository<Opportunity, Long> {

    List<Opportunity> findByStartupId(Long startupId);
}