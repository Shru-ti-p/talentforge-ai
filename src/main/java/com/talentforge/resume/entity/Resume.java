package com.talentforge.resume.entity;

import com.talentforge.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "resumes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Developer who uploaded the resume
    @ManyToOne
    @JoinColumn(name = "developer_id", nullable = false)
    private User developer;

    // Original file name
    @Column(nullable = false)
    private String fileName;

    // Location/path of uploaded resume
    private String fileUrl;

    // Extracted text from resume
    @Column(columnDefinition = "TEXT")
    private String extractedText;

    // When resume was uploaded
    private LocalDateTime uploadedAt;
}