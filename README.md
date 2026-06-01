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

- Java 21+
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

On Windows, you can also use the included Maven wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

To rebuild the frontend TypeScript after UI changes:

```bash
npm install
npm run build:frontend
```

App runs on:

```text
http://localhost:8080
```

Open that URL in your browser to use the resume maker UI.

## Frontend Files

- `src/main/resources/static/index.html` - page markup
- `src/main/resources/static/styles.css` - UI styling
- `src/main/frontend/app.ts` - TypeScript source
- `src/main/resources/static/app.js` - compiled browser JavaScript

## Add AI API Key

Set environment variable:

```bash
export AI_API_KEY=your_api_key_here
```

Or edit `src/main/resources/application.properties`.

Without an API key, the app returns demo enhanced content so you can test the flow.

## API

### Health Check

```http
GET /api/health
```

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
