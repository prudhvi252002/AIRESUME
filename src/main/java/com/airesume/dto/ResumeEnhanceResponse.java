package com.airesume.dto;

import java.util.List;

public class ResumeEnhanceResponse {
    private Long resumeId;
    private int atsScore;
    private List<String> matchedKeywords;
    private List<String> missingKeywords;
    private String originalText;
    private String enhancedResume;

    public ResumeEnhanceResponse() {}

    public ResumeEnhanceResponse(Long resumeId, int atsScore, List<String> matchedKeywords,
                                 List<String> missingKeywords, String originalText, String enhancedResume) {
        this.resumeId = resumeId;
        this.atsScore = atsScore;
        this.matchedKeywords = matchedKeywords;
        this.missingKeywords = missingKeywords;
        this.originalText = originalText;
        this.enhancedResume = enhancedResume;
    }

    public Long getResumeId() { return resumeId; }
    public void setResumeId(Long resumeId) { this.resumeId = resumeId; }
    public int getAtsScore() { return atsScore; }
    public void setAtsScore(int atsScore) { this.atsScore = atsScore; }
    public List<String> getMatchedKeywords() { return matchedKeywords; }
    public void setMatchedKeywords(List<String> matchedKeywords) { this.matchedKeywords = matchedKeywords; }
    public List<String> getMissingKeywords() { return missingKeywords; }
    public void setMissingKeywords(List<String> missingKeywords) { this.missingKeywords = missingKeywords; }
    public String getOriginalText() { return originalText; }
    public void setOriginalText(String originalText) { this.originalText = originalText; }
    public String getEnhancedResume() { return enhancedResume; }
    public void setEnhancedResume(String enhancedResume) { this.enhancedResume = enhancedResume; }
}
