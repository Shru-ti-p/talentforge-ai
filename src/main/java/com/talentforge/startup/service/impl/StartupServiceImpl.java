package com.talentforge.startup.service.impl;

import com.talentforge.startup.dto.StartupRequest;
import com.talentforge.startup.dto.StartupResponse;
import com.talentforge.startup.entity.Startup;
import com.talentforge.startup.repository.StartupRepository;
import com.talentforge.startup.service.StartupService;
import com.talentforge.user.entity.User;
import com.talentforge.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StartupServiceImpl implements StartupService {

    private final StartupRepository startupRepository;
    private final UserRepository userRepository;

    @Override
    public StartupResponse createStartup(
            StartupRequest request,
            String founderEmail
    ) {

        User founder = userRepository.findByEmail(founderEmail)
                .orElseThrow(() ->
                        new RuntimeException("Founder not found"));

        Startup startup = Startup.builder()
                .name(request.getName())
                .description(request.getDescription())
                .industry(request.getIndustry())
                .location(request.getLocation())
                .website(request.getWebsite())
                .stage(request.getStage())
                .fundingRequired(request.getFundingRequired())
                .founder(founder)
                .build();

        Startup savedStartup = startupRepository.save(startup);

        return StartupResponse.builder()
                .id(savedStartup.getId())
                .name(savedStartup.getName())
                .description(savedStartup.getDescription())
                .industry(savedStartup.getIndustry())
                .location(savedStartup.getLocation())
                .website(savedStartup.getWebsite())
                .stage(savedStartup.getStage())
                .fundingRequired(savedStartup.getFundingRequired())
                .founderName(founder.getFullName())
                .build();
    }

    @Override
    public List<StartupResponse> getAllStartups() {

        return startupRepository.findAll()
                .stream()
                .map(startup -> StartupResponse.builder()
                        .id(startup.getId())
                        .name(startup.getName())
                        .description(startup.getDescription())
                        .industry(startup.getIndustry())
                        .location(startup.getLocation())
                        .website(startup.getWebsite())
                        .stage(startup.getStage())
                        .fundingRequired(startup.getFundingRequired())
                        .founderName(
                                startup.getFounder().getFullName()
                        )
                        .build()
                )
                .toList();
    }

    @Override
    public StartupResponse getStartupById(Long startupId) {

        Startup startup = startupRepository.findById(startupId)
                .orElseThrow(() ->
                        new RuntimeException("Startup not found"));

        return StartupResponse.builder()
                .id(startup.getId())
                .name(startup.getName())
                .description(startup.getDescription())
                .industry(startup.getIndustry())
                .location(startup.getLocation())
                .website(startup.getWebsite())
                .stage(startup.getStage())
                .fundingRequired(startup.getFundingRequired())
                .founderName(
                        startup.getFounder().getFullName()
                )
                .build();
    }
    @Override
    public List<StartupResponse> getMyStartups(String founderEmail) {

        // Find currently logged-in user
        User founder = userRepository.findByEmail(founderEmail)
                .orElseThrow(() ->
                        new RuntimeException("Founder not found"));

        // Find startups created by this founder
        return startupRepository.findByFounderId(founder.getId())
                .stream()
                .map(startup -> StartupResponse.builder()
                        .id(startup.getId())
                        .name(startup.getName())
                        .description(startup.getDescription())
                        .industry(startup.getIndustry())
                        .location(startup.getLocation())
                        .website(startup.getWebsite())
                        .stage(startup.getStage())
                        .fundingRequired(startup.getFundingRequired())
                        .founderName(founder.getFullName())
                        .build()
                )
                .toList();
    }
}