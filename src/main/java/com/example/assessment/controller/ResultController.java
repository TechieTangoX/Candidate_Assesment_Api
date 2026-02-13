package com.example.assessment.controller;

import com.example.assessment.dto.ResultResponse;
import com.example.assessment.service.ResultService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/results")
public class ResultController {

    private final ResultService resultService;

    public ResultController(ResultService resultService) 
    {
        this.resultService = resultService;
    }

    //  View ranked candidate results with name
    @GetMapping("/{assessmentId}")
    public List<ResultResponse> getResults(@PathVariable Long assessmentId)
    {
    	
        return resultService.getResults(assessmentId);
    }
}
