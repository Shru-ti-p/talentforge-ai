package com.talentforge.opportunity.entity;

import com.talentforge.startup.entity.Startup;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "opportunities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Opportunity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Example: Backend Developer Intern
    @Column(nullable = false)
    private String title;

    // Detailed information about the opportunity
    @Column(nullable = false, length = 3000)
    private String description;

    // Example: INTERNSHIP, FULL_TIME, PART_TIME
    private String opportunityType;

    // Example: Java, Spring Boot, MySQL
    @Column(length = 2000)
    private String requiredSkills;

    // Example: Fresher, 0-1 Years
    private String experienceLevel;

    // Example: 20000
    private Double stipend;

    // Example: Remote, Pune, Hybrid
    private String location;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "startup_id", nullable = false)
    private Startup startup;
}