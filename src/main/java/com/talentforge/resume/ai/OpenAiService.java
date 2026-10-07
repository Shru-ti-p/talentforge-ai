package com.talentforge.resume.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.talentforge.resume.analysis.dto.AiResumeAnalysis;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OpenAiService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.model}")
    private String model;

    private final ObjectMapper objectMapper;

    private final RestClient restClient = RestClient.builder()
            .baseUrl("https://api.openai.com/v1")
            .build();


    public AiResumeAnalysis analyzeResume(
            String resumeText,
            String targetRole
    ) {

        String prompt = """
                Analyze the following resume for the target role.

                Target Role:
                %s

                Resume:
                %s

                Return ONLY valid JSON with exactly these fields:

                {
                  "resumeScore": 0,
                  "skills": [],
                  "missingSkills": [],
                  "strengths": [],
                  "interviewQuestions": [],
                  "learningPath": []
                }

                Rules:

                1. resumeScore must be an integer from 0 to 100.
                2. skills must contain skills clearly found in the resume.
                3. missingSkills should contain important skills that are relevant
                   to the target role but are missing or insufficiently demonstrated
                   in the resume.
                4. strengths should be based on evidence from the resume.
                5. interviewQuestions should contain practical interview questions
                   relevant to the target role and the candidate's resume.
                6. learningPath should contain useful steps for improving suitability
                   for the target role.
                7. Do not invent qualifications, projects, experience or skills
                   that are not present in the resume.
                8. Return JSON only. Do not use Markdown.

                """.formatted(targetRole, resumeText);


        Map<String, Object> requestBody = new HashMap<>();

        requestBody.put("model", model);
        requestBody.put("input", prompt);

        Map<String, Object> textFormat = new HashMap<>();

        textFormat.put("type", "json_schema");
        textFormat.put("name", "resume_analysis");
        textFormat.put(
                "strict",
                true
        );

        Map<String, Object> schema = new HashMap<>();

        schema.put("type", "object");

        Map<String, Object> properties = new HashMap<>();

        properties.put(
                "resumeScore",
                Map.of(
                        "type", "integer",
                        "minimum", 0,
                        "maximum", 100
                )
        );

        properties.put(
                "skills",
                Map.of(
                        "type", "array",
                        "items", Map.of("type", "string")
                )
        );

        properties.put(
                "missingSkills",
                Map.of(
                        "type", "array",
                        "items", Map.of("type", "string")
                )
        );

        properties.put(
                "strengths",
                Map.of(
                        "type", "array",
                        "items", Map.of("type", "string")
                )
        );

        properties.put(
                "interviewQuestions",
                Map.of(
                        "type", "array",
                        "items", Map.of("type", "string")
                )
        );

        properties.put(
                "learningPath",
                Map.of(
                        "type", "array",
                        "items", Map.of("type", "string")
                )
        );

        schema.put("properties", properties);

        schema.put(
                "required",
                new String[]{
                        "resumeScore",
                        "skills",
                        "missingSkills",
                        "strengths",
                        "interviewQuestions",
                        "learningPath"
                }
        );

        schema.put("additionalProperties", false);

        textFormat.put("schema", schema);

        requestBody.put(
                "text",
                Map.of(
                        "format",
                        textFormat
                )
        );


        String response = restClient.post()
                .uri("/responses")
                .header(
                        "Authorization",
                        "Bearer " + apiKey
                )
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .body(String.class);


        try {

            JsonNode root =
                    objectMapper.readTree(response);

            String jsonText = null;

            JsonNode output =
                    root.path("output");

            for (JsonNode outputItem : output) {

                JsonNode content =
                        outputItem.path("content");

                for (JsonNode contentItem : content) {

                    if ("output_text".equals(
                            contentItem.path("type").asText()
                    )) {

                        jsonText =
                                contentItem.path("text").asText();

                        break;
                    }
                }

                if (jsonText != null) {
                    break;
                }
            }


            if (jsonText == null) {

                throw new RuntimeException(
                        "AI did not return analysis text"
                );
            }


            return objectMapper.readValue(
                    jsonText,
                    AiResumeAnalysis.class
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to process OpenAI response",
                    e
            );
        }
    }
}