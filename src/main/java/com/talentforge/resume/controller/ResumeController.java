package com.talentforge.resume.controller;

import com.talentforge.resume.dto.ResumeResponse;
import com.talentforge.resume.service.ResumeService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    // Developer uploads resume
    @PostMapping("/upload")
    public ResumeResponse uploadResume(
            @RequestParam("file") MultipartFile file,
            Authentication authentication
    ) {

        return resumeService.uploadResume(
                file,
                authentication.getName()
        );
    }

    // Developer gets their uploaded resumes
    @GetMapping("/my")
    public List<ResumeResponse> getMyResumes(
            Authentication authentication
    ) {

        return resumeService.getMyResumes(
                authentication.getName()
        );
    }
}