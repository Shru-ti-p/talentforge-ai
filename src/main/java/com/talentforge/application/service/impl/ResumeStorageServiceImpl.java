package com.talentforge.application.service.impl;

import com.talentforge.application.service.ResumeStorageService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ResumeStorageServiceImpl
        implements ResumeStorageService {

    private static final String UPLOAD_DIRECTORY =
            "uploads/resumes/";

    @Override
    public String storeResume(MultipartFile file) {

        try {

            // Create uploads/resumes folder if it doesn't exist
            Path uploadPath =
                    Paths.get(UPLOAD_DIRECTORY);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Generate unique file name
            String originalFileName =
                    file.getOriginalFilename();

            String uniqueFileName =
                    UUID.randomUUID()
                            + "_"
                            + originalFileName;

            // Full path where resume will be stored
            Path filePath =
                    uploadPath.resolve(uniqueFileName);

            // Save file
            Files.copy(
                    file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            // Return file URL/path
            return "/uploads/resumes/" + uniqueFileName;

        } catch (IOException exception) {

            throw new RuntimeException(
                    "Failed to store resume",
                    exception
            );
        }
    }
}