package com.talentforge.application.service;

import org.springframework.web.multipart.MultipartFile;

public interface ResumeStorageService {

    String storeResume(MultipartFile file);
}