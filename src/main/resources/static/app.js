"use strict";
const form = document.getElementById('resume-form');
const resultCard = document.getElementById('result-card');
const scoreEl = document.getElementById('score');
const matchedEl = document.getElementById('matched');
const missingEl = document.getElementById('missing');
const enhancedEl = document.getElementById('enhanced');
const downloadLink = document.getElementById('download-link');
const statusEl = document.getElementById('status-message');
if (form) {
    form.addEventListener('submit', async (event) => {
        event.preventDefault();
        const fileInput = document.getElementById('resume');
        const jdInput = document.getElementById('jd');
        if (!fileInput || !jdInput || !fileInput.files?.length || !jdInput.value.trim()) {
            if (statusEl) {
                statusEl.textContent = 'Please upload a resume and add a job description.';
                statusEl.className = 'text-sm text-rose-600';
            }
            return;
        }
        const formData = new FormData();
        formData.append('resume', fileInput.files[0]);
        formData.append('jobDescription', jdInput.value.trim());
        if (statusEl) {
            statusEl.textContent = 'Enhancing your resume…';
            statusEl.className = 'text-sm text-sky-700';
        }
        try {
            const response = await fetch('/api/resume/enhance', {
                method: 'POST',
                body: formData,
            });
            if (!response.ok) {
                throw new Error('The resume enhancement request failed.');
            }
            const data = (await response.json());
            if (resultCard) {
                resultCard.classList.remove('hidden');
            }
            if (scoreEl) {
                scoreEl.textContent = `ATS Score: ${data.atsScore}%`;
            }
            if (matchedEl) {
                matchedEl.textContent = data.matchedKeywords.join(', ');
            }
            if (missingEl) {
                missingEl.textContent = data.missingKeywords.join(', ');
            }
            if (enhancedEl) {
                enhancedEl.textContent = data.enhancedResume;
            }
            if (downloadLink) {
                downloadLink.href = `/api/resume/${data.resumeId}/download/pdf`;
                downloadLink.classList.remove('hidden');
            }
            if (statusEl) {
                statusEl.textContent = 'Resume enhanced successfully.';
                statusEl.className = 'text-sm text-emerald-600';
            }
        }
        catch (error) {
            if (statusEl) {
                statusEl.textContent = error instanceof Error ? error.message : 'Something went wrong.';
                statusEl.className = 'text-sm text-rose-600';
            }
        }
    });
}
