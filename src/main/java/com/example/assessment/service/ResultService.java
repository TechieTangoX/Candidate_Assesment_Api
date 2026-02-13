package com.example.assessment.service;

import com.example.assessment.dto.ResultResponse;
import java.util.List;

public interface ResultService {
    List<ResultResponse> getResults(Long assessmentId);
}
