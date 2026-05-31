package com.airesume.service;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AtsScoreService {
    private static final Set<String> STOP_WORDS = Set.of(
            "the", "and", "for", "with", "you", "are", "this", "that", "will", "from", "have", "has",
            "job", "role", "candidate", "work", "team", "our", "your", "all", "any", "can", "able"
    );

    public List<String> extractKeywords(String text) {
        return Arrays.stream(text.toLowerCase().split("[^a-zA-Z0-9+#.]+"))
                .map(String::trim)
                .filter(w -> w.length() > 2)
                .filter(w -> !STOP_WORDS.contains(w))
                .distinct()
                .limit(80)
                .collect(Collectors.toList());
    }

    public List<String> matchedKeywords(String resume, String jd) {
        Set<String> resumeWords = new HashSet<>(extractKeywords(resume));
        return extractKeywords(jd).stream()
                .filter(resumeWords::contains)
                .collect(Collectors.toList());
    }

    public List<String> missingKeywords(String resume, String jd) {
        Set<String> resumeWords = new HashSet<>(extractKeywords(resume));
        return extractKeywords(jd).stream()
                .filter(k -> !resumeWords.contains(k))
                .limit(25)
                .collect(Collectors.toList());
    }

    public int calculateScore(String resume, String jd) {
        List<String> jdKeywords = extractKeywords(jd);
        if (jdKeywords.isEmpty()) return 0;
        int matched = matchedKeywords(resume, jd).size();
        return Math.min(100, (int) Math.round((matched * 100.0) / jdKeywords.size()));
    }
}
