package com.talentforge.opportunity.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpportunityResponse {

    private Long id;

    private String title;

    private String description;

    private String opportunityType;

    private String requiredSkills;

    private String experienceLevel;

    private Double stipend;

    private String location;

    private Long startupId;

    private String startupName;

    private String founderName;
}