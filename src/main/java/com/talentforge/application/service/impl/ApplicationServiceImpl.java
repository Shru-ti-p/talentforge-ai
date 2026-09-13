package com.talentforge.application.service.impl;

import com.talentforge.application.dto.ApplicationRequest;
import com.talentforge.application.dto.ApplicationResponse;
import com.talentforge.application.entity.Application;
import com.talentforge.application.entity.ApplicationStatus;
import com.talentforge.application.repository.ApplicationRepository;
import com.talentforge.application.service.ApplicationService;

import com.talentforge.opportunity.entity.Opportunity;
import com.talentforge.opportunity.repository.OpportunityRepository;

import com.talentforge.user.entity.Role;
import com.talentforge.user.entity.User;
import com.talentforge.user.repository.UserRepository;
import com.talentforge.application.dto.UpdateApplicationStatusRequest;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final OpportunityRepository opportunityRepository;
    private final UserRepository userRepository;

    @Override
    public ApplicationResponse applyForOpportunity(
            Long opportunityId,
            ApplicationRequest request,
            String developerEmail
    ) {

        // 1. Find logged-in developer
        User developer = userRepository
                .findByEmail(developerEmail)
                .orElseThrow(() ->
                        new RuntimeException("Developer not found"));

        // 2. Make sure user is actually a developer
        if (developer.getRole() != Role.DEVELOPER) {
            throw new RuntimeException(
                    "Only developers can apply for opportunities"
            );
        }

        // 3. Find opportunity
        Opportunity opportunity = opportunityRepository
                .findById(opportunityId)
                .orElseThrow(() ->
                        new RuntimeException("Opportunity not found"));

        // 4. Prevent duplicate application
        if (applicationRepository
                .existsByDeveloperIdAndOpportunityId(
                        developer.getId(),
                        opportunityId
                )) {

            throw new RuntimeException(
                    "You have already applied for this opportunity"
            );
        }

        // 5. Create application
        Application application = Application.builder()
                .developer(developer)
                .opportunity(opportunity)
                .status(ApplicationStatus.PENDING)
                .resumeUrl(request.getResumeUrl())
                .coverLetter(request.getCoverLetter())
                .appliedAt(LocalDateTime.now())
                .build();

        // 6. Save application
        Application savedApplication =
                applicationRepository.save(application);

        // 7. Return response DTO
        return mapToResponse(savedApplication);
    }

    @Override
    public List<ApplicationResponse> getMyApplications(
            String developerEmail
    ) {

        User developer = userRepository
                .findByEmail(developerEmail)
                .orElseThrow(() ->
                        new RuntimeException("Developer not found"));

        return applicationRepository
                .findByDeveloperId(developer.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ApplicationResponse> getApplicationsByOpportunity(
            Long opportunityId,
            String founderEmail
    ) {

        // Find founder
        User founder = userRepository
                .findByEmail(founderEmail)
                .orElseThrow(() ->
                        new RuntimeException("Founder not found"));

        // Find opportunity
        Opportunity opportunity = opportunityRepository
                .findById(opportunityId)
                .orElseThrow(() ->
                        new RuntimeException("Opportunity not found"));

        /*
         * Security check:
         * Only the founder who created the startup
         * should view applications.
         */
        if (!opportunity.getStartup()
                .getFounder()
                .getId()
                .equals(founder.getId())) {

            throw new RuntimeException(
                    "You are not allowed to view these applications"
            );
        }

        return applicationRepository
                .findByOpportunityId(opportunityId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    public ApplicationResponse updateApplicationStatus(
            Long applicationId,
            UpdateApplicationStatusRequest request,
            String founderEmail
    ) {

        // 1. Find logged-in founder
        User founder = userRepository
                .findByEmail(founderEmail)
                .orElseThrow(() ->
                        new RuntimeException("Founder not found"));

        // 2. Find application
        Application application = applicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));

        // 3. Get the opportunity related to this application
        Opportunity opportunity = application.getOpportunity();

        // 4. Security check:
        // Only the founder who owns the startup
        // can update this application's status
        if (!opportunity.getStartup()
                .getFounder()
                .getId()
                .equals(founder.getId())) {

            throw new RuntimeException(
                    "You are not allowed to update this application"
            );
        }

        // 5. Update status
        application.setStatus(request.getStatus());

        // 6. Save updated application
        Application updatedApplication =
                applicationRepository.save(application);

        // 7. Return response
        return mapToResponse(updatedApplication);
    }

    private ApplicationResponse mapToResponse(
            Application application
    ) {

        return ApplicationResponse.builder()

                .id(application.getId())

                .opportunityId(
                        application.getOpportunity().getId()
                )

                .opportunityTitle(
                        application.getOpportunity().getTitle()
                )

                .developerId(
                        application.getDeveloper().getId()
                )

                .developerName(
                        application.getDeveloper().getFullName()
                )

                .status(application.getStatus())

                .resumeUrl(
                        application.getResumeUrl()
                )

                .coverLetter(
                        application.getCoverLetter()
                )

                .appliedAt(
                        application.getAppliedAt()
                )

                .build();
    }
}