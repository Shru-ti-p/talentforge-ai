package com.talentforge.opportunity.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OpportunityRequest {

    private String title;

    private String description;

    private String opportunityType;

    private String requiredSkills;

    private String experienceLevel;

    private Double stipend;

    private String location;

    // The startup under which the founder is posting this opportunity
    private Long startupId;
}