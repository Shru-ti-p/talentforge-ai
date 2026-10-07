package com.talentforge.resume.service;

import com.talentforge.resume.dto.ResumeResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ResumeService {

    ResumeResponse uploadResume(
            MultipartFile file,
            String developerEmail
    );

    List<ResumeResponse> getMyResumes(
            String developerEmail
    );
}