package com.talentforge.application.dto;

import com.talentforge.application.entity.ApplicationStatus;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ApplicationResponse {

    private Long id;

    private Long opportunityId;

    private String opportunityTitle;

    private Long developerId;

    private String developerName;

    private ApplicationStatus status;

    private String resumeUrl;

    private String coverLetter;

    private LocalDateTime appliedAt;
}