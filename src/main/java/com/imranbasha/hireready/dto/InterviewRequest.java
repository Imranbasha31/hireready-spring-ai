package com.imranbasha.hireready.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record InterviewRequest(
        @NotBlank(message = "role is required") String role,
        @NotBlank(message = "skills is required") String skills,
        @Min(1) @Max(20) int questionCount
) {
}
