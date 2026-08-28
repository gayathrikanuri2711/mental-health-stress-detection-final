package com.mentalhealth.detection.service;

import com.mentalhealth.detection.dto.chat.StressAnalysisResult;
import com.mentalhealth.detection.mlfallback.MLFallbackService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class MLClientService {
    private static final Logger logger = LoggerFactory.getLogger(MLClientService.class);

    @Value("${ml.service.url:http://localhost:8000}")
    private String mlServiceUrl;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private MLFallbackService fallbackService;

    @SuppressWarnings("unchecked")
    public StressAnalysisResult predictStress(String text) {
        try {
            String endpoint = mlServiceUrl + "/predict-stress";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, String> requestBody = Collections.singletonMap("text", text);
            HttpEntity<Map<String, String>> request = new HttpEntity<>(requestBody, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(endpoint, request, Map.class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                Map<String, Object> body = response.getBody();

                Double stressScore = ((Number) body.getOrDefault("stressScore", 20.0)).doubleValue();
                String stressCategory = (String) body.getOrDefault("stressCategory", "LOW");
                String sentiment = (String) body.getOrDefault("sentiment", "NEUTRAL");
                Double sentimentScore = ((Number) body.getOrDefault("sentimentScore", 0.0)).doubleValue();
                List<String> triggers = (List<String>) body.getOrDefault("detectedTriggers", Collections.singletonList("General Life Stress"));
                String distortion = (String) body.get("cognitiveDistortion");
                Double confidence = ((Number) body.getOrDefault("confidence", 0.9)).doubleValue();

                return StressAnalysisResult.builder()
                        .stressScore(stressScore)
                        .stressCategory(stressCategory)
                        .sentiment(sentiment)
                        .sentimentScore(sentimentScore)
                        .detectedTriggers(triggers)
                        .cognitiveDistortion(distortion)
                        .confidence(confidence)
                        .build();
            }
        } catch (Exception e) {
            logger.warn("ML Service unavailable or failed ({}). Switching to internal Java NLP heuristic analyzer.", e.getMessage());
        }

        // Fallback to internal Java NLP heuristic analyzer
        return fallbackService.analyzeStress(text);
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> getAdaptiveQuestion(String stressCategory, List<String> triggers, int turnCount) {
        try {
            String endpoint = mlServiceUrl + "/adaptive-question";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("stressCategory", stressCategory);
            requestBody.put("detectedTriggers", triggers != null ? triggers : Collections.emptyList());
            requestBody.put("turnCount", turnCount);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<Map> response = restTemplate.postForEntity(endpoint, request, Map.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return response.getBody();
            }
        } catch (Exception e) {
            logger.warn("Adaptive question ML call failed. Falling back to local prompt generator.");
        }

        String prompt = fallbackService.generateAdaptivePrompt(stressCategory, triggers, turnCount);
        List<String> replies = Arrays.asList("I'm feeling a bit overwhelmed", "Work has been demanding", "I want to try a breathing exercise", "I'm doing okay today");

        Map<String, Object> fallbackRes = new HashMap<>();
        fallbackRes.put("prompt", prompt);
        fallbackRes.put("suggestedReplies", replies);
        return fallbackRes;
    }
}
