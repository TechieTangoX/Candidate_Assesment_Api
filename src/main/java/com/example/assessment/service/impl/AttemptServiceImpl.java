package com.example.assessment.service.impl;

import com.example.assessment.dto.*;
import com.example.assessment.entity.*;
import com.example.assessment.exception.ResourceNotFoundException;
import com.example.assessment.repository.*;
import com.example.assessment.service.AttemptService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttemptServiceImpl implements AttemptService {

    private final AttemptRepository attemptRepository;
    private final AssessmentRepository assessmentRepository;
    private final QuestionRepository questionRepository;

    public AttemptServiceImpl(AttemptRepository attemptRepository,
                              AssessmentRepository assessmentRepository,
                              QuestionRepository questionRepository) {
        this.attemptRepository = attemptRepository;
        this.assessmentRepository = assessmentRepository;
        this.questionRepository = questionRepository;
    }

    @Override
    public Attempt startAttempt(StartAttemptRequest request) {
        Assessment assessment = assessmentRepository.findById(request.getAssessmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Assessment not found"));

        Attempt attempt = new Attempt();
        attempt.setCandidateName(request.getCandidateName());
        attempt.setCandidateEmail(request.getCandidateEmail());
        attempt.setAssessment(assessment);
        attempt.setStatus(AttemptStatus.STARTED);
        attempt.setScore(0);

        return attemptRepository.save(attempt);
    }

    @Override
    public Attempt submitAttempt(Long attemptId, SubmitAttemptRequest request) {
        Attempt attempt = attemptRepository.findById(attemptId)
                .orElseThrow(() -> new ResourceNotFoundException("Attempt not found"));

        List<Question> questions =
                questionRepository.findByAssessmentId(attempt.getAssessment().getId());

        int score = 0;
        for (Question q : questions) {
            String ans = request.getAnswers().get(q.getId());
            if (q.getCorrectAnswer().equalsIgnoreCase(ans)) {
                score += q.getMarks();
            }
        }

        attempt.setScore(score);
        attempt.setStatus(AttemptStatus.SUBMITTED);
        return attemptRepository.save(attempt);
    }
}
