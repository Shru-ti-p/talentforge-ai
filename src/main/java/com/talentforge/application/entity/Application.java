package com.talentforge.application.entity;

import com.talentforge.opportunity.entity.Opportunity;
import com.talentforge.user.entity.User;

import jakarta.persistence.*;

import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Developer who applied
    @ManyToOne
    @JoinColumn(name = "developer_id", nullable = false)
    private User developer;

    // Opportunity being applied for
    @ManyToOne
    @JoinColumn(name = "opportunity_id", nullable = false)
    private Opportunity opportunity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApplicationStatus status;

    private String resumeUrl;

    @Column(length = 2000)
    private String coverLetter;

    private LocalDateTime appliedAt;
}