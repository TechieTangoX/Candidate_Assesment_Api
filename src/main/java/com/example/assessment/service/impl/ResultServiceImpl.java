package com.example.assessment.service.impl;

import com.example.assessment.dto.ResultResponse;
import com.example.assessment.repository.AttemptRepository;
import com.example.assessment.service.ResultService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultServiceImpl implements ResultService {

    private final AttemptRepository attemptRepository;

    public ResultServiceImpl(AttemptRepository attemptRepository) {
        this.attemptRepository = attemptRepository;
    }

    @Override
    public List<ResultResponse> getResults(Long assessmentId) {
        return attemptRepository.findByAssessmentIdOrderByScoreDesc(assessmentId)
                .stream()
                .map(a -> new ResultResponse(a.getCandidateName(), a.getScore()))
                .toList();
    }
}
