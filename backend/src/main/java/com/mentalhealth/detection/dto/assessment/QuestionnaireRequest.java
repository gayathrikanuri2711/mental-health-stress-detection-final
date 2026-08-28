package com.mentalhealth.detection.dto.assessment;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class QuestionnaireRequest {
    @NotNull
    private List<@Min(0) @Max(4) Integer> pssAnswers;

    @NotNull
    private List<@Min(0) @Max(3) Integer> gadAnswers;

    @NotNull
    @Min(0) @Max(24)
    private Double sleepHours;

    @NotNull
    private String exerciseFrequency; // NONE, OCCASIONAL, REGULAR, DAILY

    @NotNull
    @Min(0) @Max(120)
    private Double workHours;

    private List<String> primaryTriggers;

    public QuestionnaireRequest() {}

    public QuestionnaireRequest(List<Integer> pssAnswers, List<Integer> gadAnswers, Double sleepHours,
                                String exerciseFrequency, Double workHours, List<String> primaryTriggers) {
        this.pssAnswers = pssAnswers;
        this.gadAnswers = gadAnswers;
        this.sleepHours = sleepHours;
        this.exerciseFrequency = exerciseFrequency;
        this.workHours = workHours;
        this.primaryTriggers = primaryTriggers;
    }

    public List<Integer> getPssAnswers() { return pssAnswers; }
    public void setPssAnswers(List<Integer> pssAnswers) { this.pssAnswers = pssAnswers; }

    public List<Integer> getGadAnswers() { return gadAnswers; }
    public void setGadAnswers(List<Integer> gadAnswers) { this.gadAnswers = gadAnswers; }

    public Double getSleepHours() { return sleepHours; }
    public void setSleepHours(Double sleepHours) { this.sleepHours = sleepHours; }

    public String getExerciseFrequency() { return exerciseFrequency; }
    public void setExerciseFrequency(String exerciseFrequency) { this.exerciseFrequency = exerciseFrequency; }

    public Double getWorkHours() { return workHours; }
    public void setWorkHours(Double workHours) { this.workHours = workHours; }

    public List<String> getPrimaryTriggers() { return primaryTriggers; }
    public void setPrimaryTriggers(List<String> primaryTriggers) { this.primaryTriggers = primaryTriggers; }
}
