package com.talentforge.application.service;

import com.talentforge.application.dto.ApplicationRequest;
import com.talentforge.application.dto.ApplicationResponse;
import com.talentforge.application.dto.UpdateApplicationStatusRequest;

import java.util.List;

public interface ApplicationService {

    ApplicationResponse applyForOpportunity(
            Long opportunityId,
            ApplicationRequest request,
            String developerEmail
    );

    List<ApplicationResponse> getMyApplications(
            String developerEmail
    );

    List<ApplicationResponse> getApplicationsByOpportunity(
            Long opportunityId,
            String founderEmail
    );

    ApplicationResponse updateApplicationStatus(
            Long applicationId,
            UpdateApplicationStatusRequest request,
            String founderEmail
    );
}