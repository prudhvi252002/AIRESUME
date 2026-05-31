package com.airesume.service;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class PdfExportService {
    public byte[] createResumePdf(String resumeText) throws Exception {
        String html = """
                <html>
                <head>
                    <style>
                        body { font-family: Arial, sans-serif; line-height: 1.5; padding: 30px; }
                        pre { white-space: pre-wrap; font-family: Arial, sans-serif; }
                    </style>
                </head>
                <body><pre>%s</pre></body>
                </html>
                """.formatted(escapeHtml(resumeText));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PdfRendererBuilder builder = new PdfRendererBuilder();
        builder.withHtmlContent(html, null);
        builder.toStream(output);
        builder.run();
        return output.toByteArray();
    }

    private String escapeHtml(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
