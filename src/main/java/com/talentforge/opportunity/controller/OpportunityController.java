package com.talentforge.opportunity.controller;

import com.talentforge.opportunity.dto.OpportunityRequest;
import com.talentforge.opportunity.dto.OpportunityResponse;
import com.talentforge.opportunity.service.OpportunityService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/opportunities")
@RequiredArgsConstructor
public class OpportunityController {

    private final OpportunityService opportunityService;

    // Founder creates an opportunity
    @PostMapping
    public OpportunityResponse createOpportunity(
            @RequestBody OpportunityRequest request,
            Authentication authentication
    ) {

        String founderEmail = authentication.getName();

        return opportunityService.createOpportunity(
                request,
                founderEmail
        );
    }

    // Developers can browse all opportunities
    @GetMapping
    public List<OpportunityResponse> getAllOpportunities() {

        return opportunityService.getAllOpportunities();
    }

    // Get opportunities posted by a specific startup
    @GetMapping("/startup/{startupId}")
    public List<OpportunityResponse> getOpportunitiesByStartup(
            @PathVariable Long startupId
    ) {

        return opportunityService
                .getOpportunitiesByStartup(startupId);
    }
}