package com.mentalhealth.detection.controller;

import com.mentalhealth.detection.dto.suggestion.CopingLogDto;
import com.mentalhealth.detection.dto.suggestion.CopingStrategyDto;
import com.mentalhealth.detection.dto.suggestion.LogCopingRequest;
import com.mentalhealth.detection.service.SuggestionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suggestions")
public class SuggestionController {

    @Autowired
    private SuggestionService suggestionService;

    @GetMapping("/recommended")
    public ResponseEntity<List<CopingStrategyDto>> getRecommendedStrategies(@RequestParam(required = false) String level) {
        return ResponseEntity.ok(suggestionService.getStrategiesByStressLevel(level));
    }

    @GetMapping("/all")
    public ResponseEntity<List<CopingStrategyDto>> getAllStrategies() {
        return ResponseEntity.ok(suggestionService.getAllStrategies());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<CopingStrategyDto>> getStrategiesByCategory(@PathVariable String category) {
        return ResponseEntity.ok(suggestionService.getStrategiesByCategory(category));
    }

    @PostMapping("/log")
    public ResponseEntity<CopingLogDto> logStrategyCompletion(@Valid @RequestBody LogCopingRequest request) {
        return ResponseEntity.ok(suggestionService.logStrategyCompletion(request));
    }

    @GetMapping("/history")
    public ResponseEntity<List<CopingLogDto>> getCopingHistory() {
        return ResponseEntity.ok(suggestionService.getUserCopingHistory());
    }
}
