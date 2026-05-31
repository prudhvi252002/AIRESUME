package com.airesume.controller;

import com.airesume.dto.ResumeEnhanceResponse;
import com.airesume.entity.Resume;
import com.airesume.repository.ResumeRepository;
import com.airesume.service.PdfExportService;
import com.airesume.service.ResumeEnhancerService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins = "*")
public class ResumeController {
    private final ResumeEnhancerService resumeEnhancerService;
    private final ResumeRepository resumeRepository;
    private final PdfExportService pdfExportService;

    public ResumeController(ResumeEnhancerService resumeEnhancerService,
                            ResumeRepository resumeRepository,
                            PdfExportService pdfExportService) {
        this.resumeEnhancerService = resumeEnhancerService;
        this.resumeRepository = resumeRepository;
        this.pdfExportService = pdfExportService;
    }

    @PostMapping(value = "/enhance", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResumeEnhanceResponse> enhanceResume(
            @RequestParam("resume") MultipartFile resume,
            @RequestParam("jobDescription") String jobDescription
    ) throws Exception {
        return ResponseEntity.ok(resumeEnhancerService.enhance(resume, jobDescription));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resume> getResume(@PathVariable Long id) {
        return resumeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/download/pdf")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable Long id) throws Exception {
        Resume resume = resumeRepository.findById(id).orElseThrow();
        byte[] pdf = pdfExportService.createResumePdf(resume.getEnhancedResume());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=enhanced-resume.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
