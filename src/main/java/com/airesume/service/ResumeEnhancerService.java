package com.airesume.service;

import com.airesume.dto.ResumeEnhanceResponse;
import com.airesume.entity.Resume;
import com.airesume.repository.ResumeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ResumeEnhancerService {
    private final ResumeParserService parserService;
    private final AiService aiService;
    private final AtsScoreService atsScoreService;
    private final ResumeRepository resumeRepository;

    public ResumeEnhancerService(ResumeParserService parserService, AiService aiService,
                                 AtsScoreService atsScoreService, ResumeRepository resumeRepository) {
        this.parserService = parserService;
        this.aiService = aiService;
        this.atsScoreService = atsScoreService;
        this.resumeRepository = resumeRepository;
    }

    public ResumeEnhanceResponse enhance(MultipartFile file, String jobDescription) throws Exception {
        String originalText = parserService.parse(file);
        String enhancedResume = aiService.enhanceResume(originalText, jobDescription);
        int atsScore = atsScoreService.calculateScore(enhancedResume, jobDescription);

        Resume resume = new Resume();
        resume.setFileName(file.getOriginalFilename());
        resume.setOriginalText(originalText);
        resume.setJobDescription(jobDescription);
        resume.setEnhancedResume(enhancedResume);
        resume.setAtsScore(atsScore);
        Resume saved = resumeRepository.save(resume);

        return new ResumeEnhanceResponse(
                saved.getId(),
                atsScore,
                atsScoreService.matchedKeywords(enhancedResume, jobDescription),
                atsScoreService.missingKeywords(enhancedResume, jobDescription),
                originalText,
                enhancedResume
        );
    }
}
