package com.talentforge.startup.controller;

import com.talentforge.startup.dto.StartupRequest;
import com.talentforge.startup.dto.StartupResponse;
import com.talentforge.startup.service.StartupService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/startups")
@RequiredArgsConstructor
public class StartupController {

    private final StartupService startupService;

    @PostMapping
    public StartupResponse createStartup(
            @RequestBody StartupRequest request,
            Authentication authentication
    ) {

        String founderEmail = authentication.getName();

        return startupService.createStartup(
                request,
                founderEmail
        );
    }
    @GetMapping
    public List<StartupResponse> getAllStartups() {
        return startupService.getAllStartups();
    }
    @GetMapping("/my-startups")
    public List<StartupResponse> getMyStartups(
            Authentication authentication
    ) {

        String founderEmail = authentication.getName();

        return startupService.getMyStartups(founderEmail);
    }
    @GetMapping("/{startupId}")
    public StartupResponse getStartupById(
            @PathVariable Long startupId
    ) {
        return startupService.getStartupById(startupId);
    }

}