package com.imranbasha.hireready.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SkillScannerTest {

    @Test
    void findsKnownSkillsCaseInsensitively() {
        var skills = SkillScanner.scan("Java, Spring Boot, MySQL and Docker");
        assertTrue(skills.contains("java"));
        assertTrue(skills.contains("spring boot"));
        assertTrue(skills.contains("mysql"));
    }

    @Test
    void reportsJobSkillsMissingFromResume() {
        var missing = SkillScanner.missingFrom(
                "Java and SQL",
                "Needs Java, SQL, Kafka and Redis");
        assertEquals(java.util.List.of("kafka", "redis"), missing);
    }

    @Test
    void blankTextGivesNoSkills() {
        assertTrue(SkillScanner.scan("  ").isEmpty());
    }
}
