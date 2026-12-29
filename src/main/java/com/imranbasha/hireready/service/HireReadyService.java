package com.imranbasha.hireready.service;

import com.imranbasha.hireready.dto.InterviewQuestions;
import com.imranbasha.hireready.dto.InterviewRequest;
import com.imranbasha.hireready.dto.MatchRequest;
import com.imranbasha.hireready.dto.MatchResult;
import com.imranbasha.hireready.util.SkillScanner;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HireReadyService {

    private final ChatClient chatClient;

    public HireReadyService(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("""
                        You are a careful career coach for fresher software engineers.
                        Be honest and specific. Never invent experience, skills or
                        qualifications that are not present in the text you are given.
                        """)
                .build();
    }

    public MatchResult match(MatchRequest request) {
        List<String> resumeSkills = SkillScanner.scan(request.resumeText());
        List<String> missingByScan = SkillScanner.missingFrom(
                request.resumeText(), request.jobDescription());

        return chatClient.prompt()
                .user(user -> user.text("""
                                Compare this resume with the job description.

                                Keyword scan already found these skills in the resume:
                                {resumeSkills}
                                Keyword scan found these job skills missing from the resume:
                                {missingByScan}

                                Give a matchScore from 0 to 100, the matched skills,
                                the missing skills, concrete improvement suggestions
                                the candidate can act on this week, and a two-line summary.

                                RESUME:
                                {resume}

                                JOB DESCRIPTION:
                                {job}
                                """)
                        .param("resumeSkills", resumeSkills)
                        .param("missingByScan", missingByScan)
                        .param("resume", request.resumeText())
                        .param("job", request.jobDescription()))
                .call()
                .entity(MatchResult.class);
    }

    public InterviewQuestions interviewQuestions(InterviewRequest request) {
        List<String> questions = chatClient.prompt()
                .user(user -> user.text("""
                                Generate {count} interview questions for a fresher
                                applying for the role of {role}.
                                Focus on these skills: {skills}.
                                Mix concept questions, project questions and one
                                practical scenario question. Return only the questions.
                                """)
                        .param("count", request.questionCount())
                        .param("role", request.role())
                        .param("skills", request.skills()))
                .call()
                .entity(new org.springframework.core.ParameterizedTypeReference<List<String>>() {
                });
        return new InterviewQuestions(request.role(), questions == null ? List.of() : questions);
    }

    public String ask(String question) {
        return chatClient.prompt()
                .user(question)
                .call()
                .content();
    }
}
