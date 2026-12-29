package com.imranbasha.hireready.util;

import java.util.List;
import java.util.Locale;

/**
 * Small deterministic keyword scan used to ground the AI prompt.
 * It never replaces the model; it gives the model a checked starting list.
 */
public final class SkillScanner {

    private static final List<String> KNOWN_SKILLS = List.of(
            "java", "spring boot", "spring", "sql", "mysql", "postgresql", "mongodb",
            "rest api", "hibernate", "jpa", "jdbc", "docker", "kubernetes", "git",
            "github", "postman", "junit", "microservices", "kafka", "redis",
            "javascript", "react", "html", "css", "excel", "power bi", "tableau",
            "manual testing", "api testing", "agile", "linux", "aws", "azure");

    private SkillScanner() {
    }

    public static List<String> scan(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        String lower = text.toLowerCase(Locale.ROOT);
        return KNOWN_SKILLS.stream()
                .filter(lower::contains)
                .toList();
    }

    public static List<String> missingFrom(String resumeText, String jobDescription) {
        List<String> resumeSkills = scan(resumeText);
        return scan(jobDescription).stream()
                .filter(skill -> !resumeSkills.contains(skill))
                .toList();
    }
}
