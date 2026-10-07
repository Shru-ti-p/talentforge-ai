package com.talentforge.resume.analysis.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AiResumeAnalysis {

    private Integer resumeScore;

    private List<String> skills;

    private List<String> missingSkills;

    private List<String> strengths;

    private List<String> interviewQuestions;

    private List<String> learningPath;
}