package com.imranbasha.hireready.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MatchRequest(
        @NotBlank(message = "resumeText is required")
        @Size(max = 20000, message = "resumeText is too long")
        String resumeText,

        @NotBlank(message = "jobDescription is required")
        @Size(max = 20000, message = "jobDescription is too long")
        String jobDescription
) {
}
