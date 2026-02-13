package com.example.assessment.controller;

import com.example.assessment.dto.AttemptResponse;
import com.example.assessment.dto.StartAttemptRequest;
import com.example.assessment.dto.SubmitAttemptRequest;
import com.example.assessment.entity.Attempt;
import com.example.assessment.service.AttemptService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attempts")
public class AttemptController {

    private final AttemptService attemptService;

    public AttemptController(AttemptService attemptService) {
        this.attemptService = attemptService;
    }

    // 4️. Start an assessment attempt
    @PostMapping("/start")
    @ResponseStatus(HttpStatus.CREATED)
    public AttemptResponse start(@Valid @RequestBody StartAttemptRequest request) {

        Attempt attempt = attemptService.startAttempt(request);

        return new AttemptResponse(
                attempt.getId(),
                attempt.getCandidateName(),
                attempt.getCandidateEmail(),
                attempt.getScore(),
                attempt.getStatus().name()
        );
    }

    

    // 5️.  Submit answers and calculate score
    @PostMapping("/{attemptId}/submit")
    public AttemptResponse submitAttempt(
            @PathVariable Long attemptId,
            @RequestBody SubmitAttemptRequest request) {

        Attempt attempt = attemptService.submitAttempt(attemptId, request);

        return new AttemptResponse(
                attempt.getId(),
                attempt.getCandidateName(),
                attempt.getCandidateEmail(),
                attempt.getScore(),
                attempt.getStatus().name()
        );
    }

}
