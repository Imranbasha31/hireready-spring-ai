# HireReady AI

A **Spring AI** project that compares a fresher's resume with a job
description and returns a match score, matched skills, missing skills and
concrete improvement suggestions. It can also generate interview questions
for a role.

Built with **Java 21, Spring Boot 4 and Spring AI**, using a local
**Ollama** model — so it runs fully free, with no API key and no data
leaving your machine.

![HireReady AI architecture](docs/architecture.svg)

## Features

- `POST /api/match` — resume vs job description: score, matched/missing
  skills, suggestions, summary (structured JSON from the model)
- `POST /api/interview-questions` — fresher interview questions for a role
  and skill set
- `GET /api/ask?question=...` — simple chat endpoint
- Deterministic `SkillScanner` keyword check grounds the AI prompt, so the
  model starts from verified facts
- Honest system prompt: never invent experience or skills
- Friendly `503` error with setup hint when Ollama is not running

## Tech stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.1 |
| AI | Spring AI 2.0 (`ChatClient`, prompt templates, structured output) |
| Model | Ollama `llama3.2` running locally (free, no API key) |
| Build | Maven |
| Tests | JUnit 5 |

## Run it

1. Install Ollama from https://ollama.com and pull the model:

```bash
ollama pull llama3.2
```

2. Start the app (JDK 21 + Maven):

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:8080`. To use a different model or a
remote Ollama server:

```bash
OLLAMA_MODEL=qwen3.5:4b OLLAMA_BASE_URL=http://localhost:11434 mvn spring-boot:run
```

## API examples

Match a resume to a job:

```bash
curl -X POST http://localhost:8080/api/match   -H "Content-Type: application/json"   -d '{
    "resumeText": "B.Sc Computer Science 2026. Java, Spring Boot, SQL, MySQL, REST APIs, Docker, Git. Built ApprovIQ leave approval system.",
    "jobDescription": "Java backend fresher. Needs Java, Spring Boot, SQL, Kafka, Redis and microservices."
  }'
```

Example response shape:

```json
{
  "matchScore": 68,
  "matchedSkills": ["java", "spring boot", "sql"],
  "missingSkills": ["kafka", "redis", "microservices"],
  "improvementSuggestions": ["Build one small Kafka producer/consumer project"],
  "summary": "Strong Java and Spring base for a fresher role..."
}
```

Generate interview questions:

```bash
curl -X POST http://localhost:8080/api/interview-questions   -H "Content-Type: application/json"   -d '{"role": "Java Backend Developer", "skills": "Java, Spring Boot, SQL", "questionCount": 5}'
```

Ask anything:

```bash
curl "http://localhost:8080/api/ask?question=Explain%20dependency%20injection%20simply"
```

## How it works

`Controller -> Service -> Spring AI ChatClient -> Ollama`. The service first
runs a keyword scan over both texts, then puts those checked facts into the
prompt template. Spring AI maps the model reply onto a Java record, so the
API returns typed JSON instead of raw model text.

## Tests

```bash
mvn test
```

## What I would add next

- PDF resume upload with text extraction
- RAG over my own study notes (embeddings + vector store) for a study chatbot
- Streaming answers token by token
- Save match history in MySQL and show score improvement over time
- Switchable model provider (Ollama locally, OpenAI in production)

## Author

**Imran Basha** — B.Sc. Computer Science (2026), Chennai.
Java backend developer in training: Java, Spring Boot, SQL, REST APIs, Spring AI.
GitHub: [@Imranbasha31](https://github.com/Imranbasha31) ·
Portfolio: https://imran-basha-dev-portfolio.vercel.app

## More projects

| Project | Repository | Architecture diagram |
|---|---|---|
| LinkMetrics API — URL shortener with custom aliases, expiry and click analytics | [github.com/Imranbasha31/linkmetrics-api](https://github.com/Imranbasha31/linkmetrics-api) | [gitdiagram.com/Imranbasha31/linkmetrics-api](https://gitdiagram.com/Imranbasha31/linkmetrics-api) |
| HireReady Spring AI — resume vs job-description matcher and interview-question generator | [github.com/Imranbasha31/hireready-spring-ai](https://github.com/Imranbasha31/hireready-spring-ai) | [gitdiagram.com/Imranbasha31/hireready-spring-ai](https://gitdiagram.com/Imranbasha31/hireready-spring-ai) |
