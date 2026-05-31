# AI Resume Maker - Java Spring Boot Project

This project lets a user upload a basic resume, paste a Job Description, and generate an AI-enhanced ATS-friendly resume.

## Features

- Upload PDF/DOCX resume
- Paste Job Description
- Parse resume text
- Enhance resume using AI
- Calculate ATS score
- Show matched and missing keywords
- Save resume in H2 database
- Download enhanced resume as PDF

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 Database
- Apache PDFBox
- Apache POI
- OpenHTMLtoPDF
- OpenAI-compatible API integration

## Run Project

```bash
mvn spring-boot:run
```

App runs on:

```text
http://localhost:8080
```

## Add AI API Key

Set environment variable:

```bash
export AI_API_KEY=your_api_key_here
```

Or edit `src/main/resources/application.properties`.

Without an API key, the app returns demo enhanced content so you can test the flow.

## API

### Enhance Resume

```http
POST /api/resume/enhance
Content-Type: multipart/form-data
```

Form fields:

```text
resume = your PDF/DOCX file
jobDescription = pasted JD text
```

### Get Resume

```http
GET /api/resume/{id}
```

### Download PDF

```http
GET /api/resume/{id}/download/pdf
```

## Test with cURL

```bash
curl -X POST http://localhost:8080/api/resume/enhance \
  -F "resume=@sample-resume.pdf" \
  -F "jobDescription=We need a Java Spring Boot developer with REST API, SQL, Docker, AWS skills"
```
