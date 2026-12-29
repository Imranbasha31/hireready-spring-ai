package com.imranbasha.hireready.dto;

import java.util.List;

/** Structured answer the AI model must return for a resume/JD match. */
public record MatchResult(
        int matchScore,
        List<String> matchedSkills,
        List<String> missingSkills,
        List<String> improvementSuggestions,
        String summary
) {
}
