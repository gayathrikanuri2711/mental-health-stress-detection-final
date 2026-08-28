package com.mentalhealth.detection.controller;

import com.mentalhealth.detection.dto.assessment.BaselineReportResponse;
import com.mentalhealth.detection.dto.assessment.QuestionnaireRequest;
import com.mentalhealth.detection.service.QuestionnaireService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assessment")
public class QuestionnaireController {

    @Autowired
    private QuestionnaireService questionnaireService;

    @PostMapping("/submit")
    public ResponseEntity<BaselineReportResponse> submitAssessment(@Valid @RequestBody QuestionnaireRequest request) {
        BaselineReportResponse response = questionnaireService.submitAssessment(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/latest")
    public ResponseEntity<BaselineReportResponse> getLatestReport() {
        BaselineReportResponse response = questionnaireService.getLatestBaselineReport();
        if (response == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(response);
    }
}
