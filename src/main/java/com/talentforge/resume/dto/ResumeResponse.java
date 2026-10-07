package com.talentforge.resume.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ResumeResponse {

    private Long id;

    private String fileName;

    private String fileUrl;

    private LocalDateTime uploadedAt;
}