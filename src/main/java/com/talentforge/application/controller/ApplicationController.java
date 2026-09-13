package com.talentforge.application.controller;

import com.talentforge.application.dto.ApplicationRequest;
import com.talentforge.application.dto.ApplicationResponse;
import com.talentforge.application.service.ApplicationService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.talentforge.application.dto.UpdateApplicationStatusRequest;
import com.talentforge.application.dto.ResumeUploadResponse;
import com.talentforge.application.service.ResumeStorageService;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;
    private final ResumeStorageService resumeStorageService;

    // Developer applies for an opportunity
    @PostMapping("/opportunity/{opportunityId}")
    public ApplicationResponse applyForOpportunity(

            @PathVariable Long opportunityId,

            @RequestBody ApplicationRequest request,

            Authentication authentication
    ) {

        return applicationService.applyForOpportunity(
                opportunityId,
                request,
                authentication.getName()
        );
    }

    // Developer sees their applications
    @GetMapping("/my")
    public List<ApplicationResponse> getMyApplications(
            Authentication authentication
    ) {

        return applicationService.getMyApplications(
                authentication.getName()
        );
    }

    // Founder sees applications for an opportunity
    @GetMapping("/opportunity/{opportunityId}")
    public List<ApplicationResponse>
    getApplicationsByOpportunity(

            @PathVariable Long opportunityId,

            Authentication authentication
    ) {

        return applicationService
                .getApplicationsByOpportunity(
                        opportunityId,
                        authentication.getName()
                );
    }
    @PatchMapping("/{applicationId}/status")
    public ApplicationResponse updateApplicationStatus(

            @PathVariable Long applicationId,

            @RequestBody UpdateApplicationStatusRequest request,

            Authentication authentication
    ) {

        return applicationService.updateApplicationStatus(
                applicationId,
                request,
                authentication.getName()
        );
    }
    @PostMapping(
            value = "/resume/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResumeUploadResponse uploadResume(
            @RequestParam("file") MultipartFile file
    ) {

        String fileUrl =
                resumeStorageService.storeResume(file);

        return ResumeUploadResponse.builder()
                .fileName(file.getOriginalFilename())
                .fileUrl(fileUrl)
                .message("Resume uploaded successfully")
                .build();
    }
}