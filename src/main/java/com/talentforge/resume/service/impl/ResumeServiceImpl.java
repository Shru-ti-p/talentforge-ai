package com.talentforge.resume.service.impl;

import com.talentforge.resume.dto.ResumeResponse;
import com.talentforge.resume.entity.Resume;
import com.talentforge.resume.repository.ResumeRepository;
import com.talentforge.resume.service.PdfTextExtractor;
import com.talentforge.resume.service.ResumeService;
import com.talentforge.user.entity.Role;
import com.talentforge.user.entity.User;
import com.talentforge.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final PdfTextExtractor pdfTextExtractor;

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;

    private final String uploadDirectory = "uploads/resumes/";

    @Override
    public ResumeResponse uploadResume(
            MultipartFile file,
            String developerEmail
    ) {

        // 1. Find logged-in developer
        User developer = userRepository
                .findByEmail(developerEmail)
                .orElseThrow(() ->
                        new RuntimeException("Developer not found"));

        // 2. Only developers can upload resumes
        if (developer.getRole() != Role.DEVELOPER) {
            throw new RuntimeException(
                    "Only developers can upload resumes"
            );
        }

        // 3. Make sure a file was selected
        if (file.isEmpty()) {
            throw new RuntimeException("Resume file is empty");
        }

        try {

            // 4. Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(uploadDirectory);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // 5. Get original file name
            String fileName = file.getOriginalFilename();

            // 6. Save file
            Path filePath = uploadPath.resolve(fileName);

            String extractedText =
                    pdfTextExtractor.extractText(file);

            System.out.println("========== EXTRACTED RESUME TEXT ==========");
            System.out.println(extractedText);
            System.out.println("============================================");

            Files.copy(
                    file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            // 7. Create Resume entity
            Resume resume = Resume.builder()
                    .developer(developer)
                    .fileName(fileName)
                    .fileUrl(filePath.toString())
                    .extractedText(extractedText)
                    .uploadedAt(LocalDateTime.now())
                    .build();

            // 8. Save resume information in database
            Resume savedResume =
                    resumeRepository.save(resume);

            // 9. Return response
            return ResumeResponse.builder()
                    .id(savedResume.getId())
                    .fileName(savedResume.getFileName())
                    .fileUrl(savedResume.getFileUrl())
                    .uploadedAt(savedResume.getUploadedAt())
                    .build();

        } catch (IOException e) {

            throw new RuntimeException(
                    "Failed to upload resume",
                    e
            );
        }
    }

    @Override
    public List<ResumeResponse> getMyResumes(
            String developerEmail
    ) {

        // Find developer
        User developer = userRepository
                .findByEmail(developerEmail)
                .orElseThrow(() ->
                        new RuntimeException("Developer not found"));

        // Get resumes belonging to this developer
        return resumeRepository
                .findByDeveloperId(developer.getId())
                .stream()
                .map(resume -> ResumeResponse.builder()
                        .id(resume.getId())
                        .fileName(resume.getFileName())
                        .fileUrl(resume.getFileUrl())
                        .uploadedAt(resume.getUploadedAt())
                        .build()
                )
                .toList();
    }
}