type ResumeEnhanceResponse = {
  resumeId: number;
  atsScore: number;
  matchedKeywords: string[];
  missingKeywords: string[];
  enhancedResume: string;
};

const form = document.getElementById('resume-form') as HTMLFormElement | null;
const resultCard = document.getElementById('result-card') as HTMLDivElement | null;
const scoreEl = document.getElementById('score') as HTMLHeadingElement | null;
const matchedEl = document.getElementById('matched') as HTMLSpanElement | null;
const missingEl = document.getElementById('missing') as HTMLSpanElement | null;
const enhancedEl = document.getElementById('enhanced') as HTMLPreElement | null;
const downloadLink = document.getElementById('download-link') as HTMLAnchorElement | null;
const statusEl = document.getElementById('status-message') as HTMLParagraphElement | null;

if (form) {
  form.addEventListener('submit', async (event) => {
    event.preventDefault();

    const fileInput = document.getElementById('resume') as HTMLInputElement | null;
    const jdInput = document.getElementById('jd') as HTMLTextAreaElement | null;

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

      const data = (await response.json()) as ResumeEnhanceResponse;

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
    } catch (error) {
      if (statusEl) {
        statusEl.textContent = error instanceof Error ? error.message : 'Something went wrong.';
        statusEl.className = 'text-sm text-rose-600';
      }
    }
  });
}
