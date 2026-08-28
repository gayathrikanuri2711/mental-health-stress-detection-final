package com.mentalhealth.detection.dto.assessment;

import java.time.LocalDateTime;
import java.util.List;

public class BaselineReportResponse {
    private Long id;
    private Double totalScore;
    private String stressCategory;
    private Double resilienceScore;
    private Integer pssScore;
    private String pssInterpretation;
    private Integer gadScore;
    private String gadInterpretation;
    private Double sleepHours;
    private String exerciseFrequency;
    private Double workHours;
    private List<String> primaryTriggers;
    private String vulnerabilityNotes;
    private List<String> personalizedKeyRecommendations;
    private LocalDateTime createdAt;

    public BaselineReportResponse() {}

    public BaselineReportResponse(Long id, Double totalScore, String stressCategory, Double resilienceScore,
                                  Integer pssScore, String pssInterpretation, Integer gadScore,
                                  String gadInterpretation, Double sleepHours, String exerciseFrequency,
                                  Double workHours, List<String> primaryTriggers, String vulnerabilityNotes,
                                  List<String> personalizedKeyRecommendations, LocalDateTime createdAt) {
        this.id = id;
        this.totalScore = totalScore;
        this.stressCategory = stressCategory;
        this.resilienceScore = resilienceScore;
        this.pssScore = pssScore;
        this.pssInterpretation = pssInterpretation;
        this.gadScore = gadScore;
        this.gadInterpretation = gadInterpretation;
        this.sleepHours = sleepHours;
        this.exerciseFrequency = exerciseFrequency;
        this.workHours = workHours;
        this.primaryTriggers = primaryTriggers;
        this.vulnerabilityNotes = vulnerabilityNotes;
        this.personalizedKeyRecommendations = personalizedKeyRecommendations;
        this.createdAt = createdAt;
    }

    public static BaselineReportResponseBuilder builder() {
        return new BaselineReportResponseBuilder();
    }

    public static class BaselineReportResponseBuilder {
        private Long id;
        private Double totalScore;
        private String stressCategory;
        private Double resilienceScore;
        private Integer pssScore;
        private String pssInterpretation;
        private Integer gadScore;
        private String gadInterpretation;
        private Double sleepHours;
        private String exerciseFrequency;
        private Double workHours;
        private List<String> primaryTriggers;
        private String vulnerabilityNotes;
        private List<String> personalizedKeyRecommendations;
        private LocalDateTime createdAt;

        public BaselineReportResponseBuilder id(Long id) { this.id = id; return this; }
        public BaselineReportResponseBuilder totalScore(Double totalScore) { this.totalScore = totalScore; return this; }
        public BaselineReportResponseBuilder stressCategory(String stressCategory) { this.stressCategory = stressCategory; return this; }
        public BaselineReportResponseBuilder resilienceScore(Double resilienceScore) { this.resilienceScore = resilienceScore; return this; }
        public BaselineReportResponseBuilder pssScore(Integer pssScore) { this.pssScore = pssScore; return this; }
        public BaselineReportResponseBuilder pssInterpretation(String pssInterpretation) { this.pssInterpretation = pssInterpretation; return this; }
        public BaselineReportResponseBuilder gadScore(Integer gadScore) { this.gadScore = gadScore; return this; }
        public BaselineReportResponseBuilder gadInterpretation(String gadInterpretation) { this.gadInterpretation = gadInterpretation; return this; }
        public BaselineReportResponseBuilder sleepHours(Double sleepHours) { this.sleepHours = sleepHours; return this; }
        public BaselineReportResponseBuilder exerciseFrequency(String exerciseFrequency) { this.exerciseFrequency = exerciseFrequency; return this; }
        public BaselineReportResponseBuilder workHours(Double workHours) { this.workHours = workHours; return this; }
        public BaselineReportResponseBuilder primaryTriggers(List<String> primaryTriggers) { this.primaryTriggers = primaryTriggers; return this; }
        public BaselineReportResponseBuilder vulnerabilityNotes(String vulnerabilityNotes) { this.vulnerabilityNotes = vulnerabilityNotes; return this; }
        public BaselineReportResponseBuilder personalizedKeyRecommendations(List<String> personalizedKeyRecommendations) { this.personalizedKeyRecommendations = personalizedKeyRecommendations; return this; }
        public BaselineReportResponseBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public BaselineReportResponse build() {
            return new BaselineReportResponse(id, totalScore, stressCategory, resilienceScore, pssScore, pssInterpretation, gadScore, gadInterpretation, sleepHours, exerciseFrequency, workHours, primaryTriggers, vulnerabilityNotes, personalizedKeyRecommendations, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getTotalScore() { return totalScore; }
    public void setTotalScore(Double totalScore) { this.totalScore = totalScore; }

    public String getStressCategory() { return stressCategory; }
    public void setStressCategory(String stressCategory) { this.stressCategory = stressCategory; }

    public Double getResilienceScore() { return resilienceScore; }
    public void setResilienceScore(Double resilienceScore) { this.resilienceScore = resilienceScore; }

    public Integer getPssScore() { return pssScore; }
    public void setPssScore(Integer pssScore) { this.pssScore = pssScore; }

    public String getPssInterpretation() { return pssInterpretation; }
    public void setPssInterpretation(String pssInterpretation) { this.pssInterpretation = pssInterpretation; }

    public Integer getGadScore() { return gadScore; }
    public void setGadScore(Integer gadScore) { this.gadScore = gadScore; }

    public String getGadInterpretation() { return gadInterpretation; }
    public void setGadInterpretation(String gadInterpretation) { this.gadInterpretation = gadInterpretation; }

    public Double getSleepHours() { return sleepHours; }
    public void setSleepHours(Double sleepHours) { this.sleepHours = sleepHours; }

    public String getExerciseFrequency() { return exerciseFrequency; }
    public void setExerciseFrequency(String exerciseFrequency) { this.exerciseFrequency = exerciseFrequency; }

    public Double getWorkHours() { return workHours; }
    public void setWorkHours(Double workHours) { this.workHours = workHours; }

    public List<String> getPrimaryTriggers() { return primaryTriggers; }
    public void setPrimaryTriggers(List<String> primaryTriggers) { this.primaryTriggers = primaryTriggers; }

    public String getVulnerabilityNotes() { return vulnerabilityNotes; }
    public void setVulnerabilityNotes(String vulnerabilityNotes) { this.vulnerabilityNotes = vulnerabilityNotes; }

    public List<String> getPersonalizedKeyRecommendations() { return personalizedKeyRecommendations; }
    public void setPersonalizedKeyRecommendations(List<String> personalizedKeyRecommendations) { this.personalizedKeyRecommendations = personalizedKeyRecommendations; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
