package com.talentforge.startup.service;

import com.talentforge.startup.dto.StartupRequest;
import com.talentforge.startup.dto.StartupResponse;

import java.util.List;

public interface StartupService {

    StartupResponse createStartup(
            StartupRequest request,
            String founderEmail
    );

    List<StartupResponse> getAllStartups();

    StartupResponse getStartupById(Long startupId);

    List<StartupResponse> getMyStartups(String founderEmail);
}