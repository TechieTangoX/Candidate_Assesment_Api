package com.example.assessment.service.impl;

import com.example.assessment.dto.*;
import com.example.assessment.entity.*;
import com.example.assessment.exception.ResourceNotFoundException;
import com.example.assessment.repository.*;
import com.example.assessment.service.AssessmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssessmentServiceImpl implements AssessmentService {

    private final AssessmentRepository assessmentRepository;
    private final QuestionRepository questionRepository;

    public AssessmentServiceImpl(AssessmentRepository assessmentRepository,
                                 QuestionRepository questionRepository) {
        this.assessmentRepository = assessmentRepository;
        this.questionRepository = questionRepository;
    }

    @Override
    public Assessment createAssessment(AssessmentRequest request) {
        Assessment assessment = new Assessment();
        assessment.setTitle(request.getTitle());
        assessment.setDuration(request.getDuration());
        assessment.setTotalMarks(request.getTotalMarks());
        return assessmentRepository.save(assessment);
    }

    @Override
    public void addQuestion(Long assessmentId, QuestionRequest request) {
        Assessment assessment = assessmentRepository.findById(assessmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment not found"));

        Question q = new Question();
        q.setAssessment(assessment);
        q.setQuestionText(request.getQuestionText());
        q.setOptionA(request.getOptionA());
        q.setOptionB(request.getOptionB());
        q.setOptionC(request.getOptionC());
        q.setOptionD(request.getOptionD());
        q.setCorrectAnswer(request.getCorrectAnswer());
        q.setMarks(request.getMarks());

        questionRepository.save(q);
    }

    @Override
    public List<Assessment> getAllAssessments() {
        return assessmentRepository.findAll();
    }
}
