package com.talentforge.opportunity.service;

import com.talentforge.opportunity.dto.OpportunityRequest;
import com.talentforge.opportunity.dto.OpportunityResponse;

import java.util.List;

public interface OpportunityService {

    OpportunityResponse createOpportunity(
            OpportunityRequest request,
            String founderEmail
    );

    List<OpportunityResponse> getAllOpportunities();

    List<OpportunityResponse> getOpportunitiesByStartup(
            Long startupId
    );
}