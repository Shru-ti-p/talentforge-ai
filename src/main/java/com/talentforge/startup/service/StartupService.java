package com.talentforge.startup.service;

import com.talentforge.startup.dto.StartupRequest;
import com.talentforge.startup.dto.StartupResponse;

public interface StartupService {

    StartupResponse createStartup(
            StartupRequest request,
            String founderEmail
    );
}