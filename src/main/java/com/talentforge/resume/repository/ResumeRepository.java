package com.talentforge.resume.repository;

import com.talentforge.resume.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    // Get all resumes uploaded by a developer
    List<Resume> findByDeveloperId(Long developerId);
}