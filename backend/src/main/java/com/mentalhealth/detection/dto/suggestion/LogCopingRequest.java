package com.mentalhealth.detection.dto.suggestion;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class LogCopingRequest {
    @NotNull(message = "Strategy ID is required")
    private Long strategyId;

    @NotNull(message = "Pre-exercise stress rating is required (1-10)")
    @Min(1) @Max(10)
    private Integer preStressRating;

    @NotNull(message = "Post-exercise stress rating is required (1-10)")
    @Min(1) @Max(10)
    private Integer postStressRating;

    private Integer durationSeconds;
    private String notes;

    public LogCopingRequest() {}

    public LogCopingRequest(Long strategyId, Integer preStressRating, Integer postStressRating, Integer durationSeconds, String notes) {
        this.strategyId = strategyId;
        this.preStressRating = preStressRating;
        this.postStressRating = postStressRating;
        this.durationSeconds = durationSeconds;
        this.notes = notes;
    }

    public Long getStrategyId() { return strategyId; }
    public void setStrategyId(Long strategyId) { this.strategyId = strategyId; }

    public Integer getPreStressRating() { return preStressRating; }
    public void setPreStressRating(Integer preStressRating) { this.preStressRating = preStressRating; }

    public Integer getPostStressRating() { return postStressRating; }
    public void setPostStressRating(Integer postStressRating) { this.postStressRating = postStressRating; }

    public Integer getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(Integer durationSeconds) { this.durationSeconds = durationSeconds; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
