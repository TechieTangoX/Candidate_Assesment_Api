package com.example.assessment.service;

import com.example.assessment.dto.AssessmentRequest;
import com.example.assessment.dto.QuestionRequest;
import com.example.assessment.entity.Assessment;

import java.util.List;

public interface AssessmentService {

    Assessment createAssessment(AssessmentRequest request);

    void addQuestion(Long assessmentId, QuestionRequest request);

    List<Assessment> getAllAssessments();
}
