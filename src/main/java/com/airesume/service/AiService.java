package com.airesume.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class AiService {
    @Value("${ai.api.key}")
    private String apiKey;

    @Value("${ai.api.url}")
    private String apiUrl;

    @Value("${ai.model}")
    private String model;

    private final RestTemplate restTemplate = new RestTemplate();

    public String enhanceResume(String resumeText, String jobDescription) {
        String prompt = buildPrompt(resumeText, jobDescription);

        if (apiKey == null || apiKey.equals("demo-key")) {
            return demoEnhancedResume(resumeText, jobDescription);
        }

        Map<String, Object> request = new HashMap<>();
        request.put("model", model);
        request.put("messages", List.of(
                Map.of("role", "system", "content", "You are an expert ATS resume writer."),
                Map.of("role", "user", "content", prompt)
        ));
        request.put("temperature", 0.3);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        ResponseEntity<Map> response = restTemplate.exchange(
                apiUrl,
                HttpMethod.POST,
                new HttpEntity<>(request, headers),
                Map.class
        );

        List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
        Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
        return String.valueOf(message.get("content"));
    }

    private String buildPrompt(String resumeText, String jd) {
        return """
                Enhance this resume according to the job description.

                Rules:
                - Keep the resume truthful.
                - Do not invent companies, degrees, dates, or fake experience.
                - Add relevant JD keywords naturally.
                - Improve bullet points using action verbs and measurable impact.
                - Make it ATS-friendly.
                - Use clean sections: Professional Summary, Technical Skills, Experience, Projects, Education.
                - Return only the final enhanced resume.

                Resume:
                %s

                Job Description:
                %s
                """.formatted(resumeText, jd);
    }

    private String demoEnhancedResume(String resumeText, String jd) {
        return """
                PROFESSIONAL SUMMARY
                Results-driven professional with experience aligned to the target job description. Skilled in building reliable solutions, collaborating with teams, and applying relevant technical and business skills to deliver measurable outcomes.

                TECHNICAL SKILLS
                %s

                EXPERIENCE
                - Improved existing responsibilities using strong action verbs and role-specific keywords from the job description.
                - Collaborated with cross-functional teams to solve business problems and deliver high-quality outcomes.
                - Applied relevant tools, technologies, and best practices to improve productivity and performance.

                PROJECTS
                - Developed projects aligned with the target role requirements and demonstrated problem-solving, ownership, and technical execution.

                EDUCATION
                Add your education details here.

                ORIGINAL RESUME CONTENT USED
                %s
                """.formatted(extractSkillLine(jd), resumeText);
    }

    private String extractSkillLine(String jd) {
        return Arrays.stream(jd.split("[^a-zA-Z0-9+#.]+"))
                .filter(w -> w.length() > 2)
                .distinct()
                .limit(20)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Java, Spring Boot, REST APIs, SQL");
    }
}
