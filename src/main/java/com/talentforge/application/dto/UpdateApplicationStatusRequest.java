package com.talentforge.application.dto;

import com.talentforge.application.entity.ApplicationStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateApplicationStatusRequest {

    private ApplicationStatus status;
}