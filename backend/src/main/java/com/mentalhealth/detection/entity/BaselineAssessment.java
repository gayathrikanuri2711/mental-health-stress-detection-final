package com.mentalhealth.detection.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "baseline_assessments")
public class BaselineAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private Double totalScore; // 0 to 100

    @Column(nullable = false, length = 50)
    private String stressCategory; // LOW, MODERATE, HIGH, SEVERE

    @Column(nullable = false)
    private Double resilienceScore; // 0 to 100

    @Column(nullable = false)
    private Integer pssScore; // 0 to 40

    @Column(nullable = false)
    private Integer gadScore; // 0 to 21

    @Column(nullable = false)
    private Double sleepHours;

    @Column(nullable = false, length = 50)
    private String exerciseFrequency;

    @Column(nullable = false)
    private Double workHours;

    @Column(length = 255)
    private String primaryTriggers;

    @Column(columnDefinition = "TEXT")
    private String vulnerabilityNotes;

    private LocalDateTime createdAt = LocalDateTime.now();

    public BaselineAssessment() {}

    public BaselineAssessment(Long id, User user, Double totalScore, String stressCategory,
                              Double resilienceScore, Integer pssScore, Integer gadScore,
                              Double sleepHours, String exerciseFrequency, Double workHours,
                              String primaryTriggers, String vulnerabilityNotes, LocalDateTime createdAt) {
        this.id = id;
        this.user = user;
        this.totalScore = totalScore;
        this.stressCategory = stressCategory;
        this.resilienceScore = resilienceScore;
        this.pssScore = pssScore;
        this.gadScore = gadScore;
        this.sleepHours = sleepHours;
        this.exerciseFrequency = exerciseFrequency;
        this.workHours = workHours;
        this.primaryTriggers = primaryTriggers;
        this.vulnerabilityNotes = vulnerabilityNotes;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public static BaselineAssessmentBuilder builder() {
        return new BaselineAssessmentBuilder();
    }

    public static class BaselineAssessmentBuilder {
        private Long id;
        private User user;
        private Double totalScore;
        private String stressCategory;
        private Double resilienceScore;
        private Integer pssScore;
        private Integer gadScore;
        private Double sleepHours;
        private String exerciseFrequency;
        private Double workHours;
        private String primaryTriggers;
        private String vulnerabilityNotes;
        private LocalDateTime createdAt = LocalDateTime.now();

        public BaselineAssessmentBuilder id(Long id) { this.id = id; return this; }
        public BaselineAssessmentBuilder user(User user) { this.user = user; return this; }
        public BaselineAssessmentBuilder totalScore(Double totalScore) { this.totalScore = totalScore; return this; }
        public BaselineAssessmentBuilder stressCategory(String stressCategory) { this.stressCategory = stressCategory; return this; }
        public BaselineAssessmentBuilder resilienceScore(Double resilienceScore) { this.resilienceScore = resilienceScore; return this; }
        public BaselineAssessmentBuilder pssScore(Integer pssScore) { this.pssScore = pssScore; return this; }
        public BaselineAssessmentBuilder gadScore(Integer gadScore) { this.gadScore = gadScore; return this; }
        public BaselineAssessmentBuilder sleepHours(Double sleepHours) { this.sleepHours = sleepHours; return this; }
        public BaselineAssessmentBuilder exerciseFrequency(String exerciseFrequency) { this.exerciseFrequency = exerciseFrequency; return this; }
        public BaselineAssessmentBuilder workHours(Double workHours) { this.workHours = workHours; return this; }
        public BaselineAssessmentBuilder primaryTriggers(String primaryTriggers) { this.primaryTriggers = primaryTriggers; return this; }
        public BaselineAssessmentBuilder vulnerabilityNotes(String vulnerabilityNotes) { this.vulnerabilityNotes = vulnerabilityNotes; return this; }
        public BaselineAssessmentBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public BaselineAssessment build() {
            return new BaselineAssessment(id, user, totalScore, stressCategory, resilienceScore, pssScore, gadScore,
                    sleepHours, exerciseFrequency, workHours, primaryTriggers, vulnerabilityNotes, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Double getTotalScore() { return totalScore; }
    public void setTotalScore(Double totalScore) { this.totalScore = totalScore; }

    public String getStressCategory() { return stressCategory; }
    public void setStressCategory(String stressCategory) { this.stressCategory = stressCategory; }

    public Double getResilienceScore() { return resilienceScore; }
    public void setResilienceScore(Double resilienceScore) { this.resilienceScore = resilienceScore; }

    public Integer getPssScore() { return pssScore; }
    public void setPssScore(Integer pssScore) { this.pssScore = pssScore; }

    public Integer getGadScore() { return gadScore; }
    public void setGadScore(Integer gadScore) { this.gadScore = gadScore; }

    public Double getSleepHours() { return sleepHours; }
    public void setSleepHours(Double sleepHours) { this.sleepHours = sleepHours; }

    public String getExerciseFrequency() { return exerciseFrequency; }
    public void setExerciseFrequency(String exerciseFrequency) { this.exerciseFrequency = exerciseFrequency; }

    public Double getWorkHours() { return workHours; }
    public void setWorkHours(Double workHours) { this.workHours = workHours; }

    public String getPrimaryTriggers() { return primaryTriggers; }
    public void setPrimaryTriggers(String primaryTriggers) { this.primaryTriggers = primaryTriggers; }

    public String getVulnerabilityNotes() { return vulnerabilityNotes; }
    public void setVulnerabilityNotes(String vulnerabilityNotes) { this.vulnerabilityNotes = vulnerabilityNotes; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
