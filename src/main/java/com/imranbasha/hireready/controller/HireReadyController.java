package com.imranbasha.hireready.controller;

import com.imranbasha.hireready.dto.InterviewQuestions;
import com.imranbasha.hireready.dto.InterviewRequest;
import com.imranbasha.hireready.dto.MatchRequest;
import com.imranbasha.hireready.dto.MatchResult;
import com.imranbasha.hireready.service.HireReadyService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HireReadyController {

    private final HireReadyService service;

    public HireReadyController(HireReadyService service) {
        this.service = service;
    }

    @PostMapping("/match")
    public MatchResult match(@Valid @RequestBody MatchRequest request) {
        return service.match(request);
    }

    @PostMapping("/interview-questions")
    public InterviewQuestions interviewQuestions(@Valid @RequestBody InterviewRequest request) {
        return service.interviewQuestions(request);
    }

    @GetMapping("/ask")
    public Map<String, String> ask(@RequestParam @NotBlank String question) {
        return Map.of("question", question, "answer", service.ask(question));
    }
}
