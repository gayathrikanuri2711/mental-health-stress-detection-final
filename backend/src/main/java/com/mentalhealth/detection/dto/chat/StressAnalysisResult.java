package com.mentalhealth.detection.dto.chat;

import java.util.ArrayList;
import java.util.List;

public class StressAnalysisResult {
    private Double stressScore; // 0 to 100
    private String stressCategory; // LOW, MODERATE, HIGH, SEVERE
    private String sentiment; // POSITIVE, NEUTRAL, NEGATIVE
    private Double sentimentScore;
    private List<String> detectedTriggers = new ArrayList<>();
    private String cognitiveDistortion;
    private Double confidence;

    public StressAnalysisResult() {}

    public StressAnalysisResult(Double stressScore, String stressCategory, String sentiment,
                                Double sentimentScore, List<String> detectedTriggers,
                                String cognitiveDistortion, Double confidence) {
        this.stressScore = stressScore;
        this.stressCategory = stressCategory;
        this.sentiment = sentiment;
        this.sentimentScore = sentimentScore;
        this.detectedTriggers = detectedTriggers != null ? detectedTriggers : new ArrayList<>();
        this.cognitiveDistortion = cognitiveDistortion;
        this.confidence = confidence;
    }

    public static StressAnalysisResultBuilder builder() {
        return new StressAnalysisResultBuilder();
    }

    public static class StressAnalysisResultBuilder {
        private Double stressScore;
        private String stressCategory;
        private String sentiment;
        private Double sentimentScore;
        private List<String> detectedTriggers = new ArrayList<>();
        private String cognitiveDistortion;
        private Double confidence;

        public StressAnalysisResultBuilder stressScore(Double stressScore) { this.stressScore = stressScore; return this; }
        public StressAnalysisResultBuilder stressCategory(String stressCategory) { this.stressCategory = stressCategory; return this; }
        public StressAnalysisResultBuilder sentiment(String sentiment) { this.sentiment = sentiment; return this; }
        public StressAnalysisResultBuilder sentimentScore(Double sentimentScore) { this.sentimentScore = sentimentScore; return this; }
        public StressAnalysisResultBuilder detectedTriggers(List<String> detectedTriggers) { this.detectedTriggers = detectedTriggers; return this; }
        public StressAnalysisResultBuilder cognitiveDistortion(String cognitiveDistortion) { this.cognitiveDistortion = cognitiveDistortion; return this; }
        public StressAnalysisResultBuilder confidence(Double confidence) { this.confidence = confidence; return this; }

        public StressAnalysisResult build() {
            return new StressAnalysisResult(stressScore, stressCategory, sentiment, sentimentScore, detectedTriggers, cognitiveDistortion, confidence);
        }
    }

    public Double getStressScore() { return stressScore; }
    public void setStressScore(Double stressScore) { this.stressScore = stressScore; }

    public String getStressCategory() { return stressCategory; }
    public void setStressCategory(String stressCategory) { this.stressCategory = stressCategory; }

    public String getSentiment() { return sentiment; }
    public void setSentiment(String sentiment) { this.sentiment = sentiment; }

    public Double getSentimentScore() { return sentimentScore; }
    public void setSentimentScore(Double sentimentScore) { this.sentimentScore = sentimentScore; }

    public List<String> getDetectedTriggers() { return detectedTriggers; }
    public void setDetectedTriggers(List<String> detectedTriggers) { this.detectedTriggers = detectedTriggers; }

    public String getCognitiveDistortion() { return cognitiveDistortion; }
    public void setCognitiveDistortion(String cognitiveDistortion) { this.cognitiveDistortion = cognitiveDistortion; }

    public Double getConfidence() { return confidence; }
    public void setConfidence(Double confidence) { this.confidence = confidence; }
}
