package com.talentforge.opportunity.service.impl;

import com.talentforge.opportunity.dto.OpportunityRequest;
import com.talentforge.opportunity.dto.OpportunityResponse;
import com.talentforge.opportunity.entity.Opportunity;
import com.talentforge.opportunity.repository.OpportunityRepository;
import com.talentforge.opportunity.service.OpportunityService;
import com.talentforge.startup.entity.Startup;
import com.talentforge.startup.repository.StartupRepository;
import com.talentforge.user.entity.User;
import com.talentforge.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OpportunityServiceImpl implements OpportunityService {

    private final OpportunityRepository opportunityRepository;
    private final StartupRepository startupRepository;
    private final UserRepository userRepository;

    @Override
    public OpportunityResponse createOpportunity(
            OpportunityRequest request,
            String founderEmail
    ) {

        // 1. Find the logged-in founder
        User founder = userRepository.findByEmail(founderEmail)
                .orElseThrow(() ->
                        new RuntimeException("Founder not found"));

        // 2. Find the startup
        Startup startup = startupRepository.findById(request.getStartupId())
                .orElseThrow(() ->
                        new RuntimeException("Startup not found"));

        // 3. Verify that this startup belongs to the logged-in founder
        if (!startup.getFounder().getId().equals(founder.getId())) {
            throw new RuntimeException(
                    "You are not allowed to post opportunities for this startup"
            );
        }

        // 4. Create opportunity
        Opportunity opportunity = Opportunity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .opportunityType(request.getOpportunityType())
                .requiredSkills(request.getRequiredSkills())
                .experienceLevel(request.getExperienceLevel())
                .stipend(request.getStipend())
                .location(request.getLocation())
                .startup(startup)
                .build();

        // 5. Save opportunity
        Opportunity savedOpportunity =
                opportunityRepository.save(opportunity);

        // 6. Convert Entity → Response DTO
        return mapToResponse(savedOpportunity);
    }

    @Override
    public List<OpportunityResponse> getAllOpportunities() {

        return opportunityRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<OpportunityResponse> getOpportunitiesByStartup(
            Long startupId
    ) {

        return opportunityRepository.findByStartupId(startupId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Converts Opportunity Entity into OpportunityResponse DTO
    private OpportunityResponse mapToResponse(
            Opportunity opportunity
    ) {

        return OpportunityResponse.builder()
                .id(opportunity.getId())
                .title(opportunity.getTitle())
                .description(opportunity.getDescription())
                .opportunityType(opportunity.getOpportunityType())
                .requiredSkills(opportunity.getRequiredSkills())
                .experienceLevel(opportunity.getExperienceLevel())
                .stipend(opportunity.getStipend())
                .location(opportunity.getLocation())
                .startupId(opportunity.getStartup().getId())
                .startupName(opportunity.getStartup().getName())
                .founderName(
                        opportunity.getStartup()
                                .getFounder()
                                .getFullName()
                )
                .build();
    }
}