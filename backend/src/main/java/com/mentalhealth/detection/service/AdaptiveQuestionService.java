package com.mentalhealth.detection.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AdaptiveQuestionService {

    @Autowired
    private MLClientService mlClientService;

    public Map<String, Object> determineNextCompanionStep(String stressCategory, List<String> triggers, int conversationTurn) {
        return mlClientService.getAdaptiveQuestion(stressCategory, triggers, conversationTurn);
    }
}
