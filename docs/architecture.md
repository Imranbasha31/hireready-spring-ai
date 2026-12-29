# Architecture

![HireReady AI architecture](architecture.svg)

## Flow

1. Client sends resume text and a job description.
2. `HireReadyController` validates the request.
3. `SkillScanner` runs a deterministic keyword check so the prompt starts
   from verified facts instead of model guesses.
4. `HireReadyService` builds a prompt template and calls the local Ollama
   model through Spring AI `ChatClient`.
5. The model answer is mapped directly onto the `MatchResult` Java record
   (structured output), so the API returns clean JSON.

Interactive version: https://gitdiagram.com/Imranbasha31/hireready-spring-ai
