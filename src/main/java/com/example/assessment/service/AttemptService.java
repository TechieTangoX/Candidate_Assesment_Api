package com.example.assessment.service;

import com.example.assessment.dto.StartAttemptRequest;
import com.example.assessment.dto.SubmitAttemptRequest;
import com.example.assessment.entity.Attempt;

public interface AttemptService {

    Attempt startAttempt(StartAttemptRequest request);

    Attempt submitAttempt(Long attemptId, SubmitAttemptRequest request);
}
