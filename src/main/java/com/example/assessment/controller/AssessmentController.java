package com.example.assessment.controller;

import com.example.assessment.dto.AssessmentRequest;
import com.example.assessment.dto.AssessmentResponse;
import com.example.assessment.dto.QuestionRequest;
import com.example.assessment.entity.Assessment;
import com.example.assessment.service.AssessmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assessments")
public class AssessmentController {

    private final AssessmentService assessmentService;

    public AssessmentController(AssessmentService assessmentService) {
        this.assessmentService = assessmentService;
    }

    // Creating a new assessment
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AssessmentResponse createAssessment(@Valid @RequestBody AssessmentRequest request)
    {
        Assessment assessment = assessmentService.createAssessment(request);

        return new AssessmentResponse(
                assessment.getId(),
                assessment.getTitle(),
                assessment.getDuration(),
                assessment.getTotalMarks()
        );
    }

 
    // Adding questions to an assessment 
    @PostMapping("/{assessmentId}/questions")
    @ResponseStatus(HttpStatus.CREATED)
    public void addQuestion( @PathVariable Long assessmentId, @Valid @RequestBody QuestionRequest request) 
    {
        assessmentService.addQuestion(assessmentId, request);
    }

    
    
    // Get all assessments what added
    @GetMapping
    public List<AssessmentResponse> getAllAssessments() 
    {

        return assessmentService.getAllAssessments()
                .stream()
                .map(a -> new AssessmentResponse(
                        a.getId(),
                        a.getTitle(),
                        a.getDuration(),
                        a.getTotalMarks()
                ))
                .toList();
        
    }
}
