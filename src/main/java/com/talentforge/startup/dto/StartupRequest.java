package com.talentforge.startup.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StartupRequest {

    private String name;

    private String description;

    private String industry;

    private String location;

    private String website;

    private String stage;

    private Double fundingRequired;
}