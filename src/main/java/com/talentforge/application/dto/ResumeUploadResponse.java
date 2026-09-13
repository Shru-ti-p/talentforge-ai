package com.talentforge.application.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ResumeUploadResponse {

    private String fileName;

    private String fileUrl;

    private String message;
}