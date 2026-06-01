package com.airesume.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/api/health")
    public String home() {
        return "AI Resume Maker API is running. Use POST /api/resume/enhance";
    }
}
