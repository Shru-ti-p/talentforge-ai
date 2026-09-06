package com.talentforge.startup.entity;

import com.talentforge.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "startups")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Startup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 2000)
    private String description;

    private String industry;

    private String location;

    private String website;

    private String stage;

    private Double fundingRequired;

    @ManyToOne
    @JoinColumn(name = "founder_id", nullable = false)
    private User founder;
}