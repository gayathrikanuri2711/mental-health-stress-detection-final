package com.mentalhealth.detection.dto.suggestion;

import java.time.LocalDateTime;

public class CopingLogDto {
    private Long id;
    private Long strategyId;
    private String strategyTitle;
    private String category;
    private Integer preStressRating;
    private Integer postStressRating;
    private Integer stressReduction;
    private Integer durationSeconds;
    private String notes;
    private LocalDateTime completedAt;

    public CopingLogDto() {}

    public CopingLogDto(Long id, Long strategyId, String strategyTitle, String category,
                        Integer preStressRating, Integer postStressRating, Integer stressReduction,
                        Integer durationSeconds, String notes, LocalDateTime completedAt) {
        this.id = id;
        this.strategyId = strategyId;
        this.strategyTitle = strategyTitle;
        this.category = category;
        this.preStressRating = preStressRating;
        this.postStressRating = postStressRating;
        this.stressReduction = stressReduction;
        this.durationSeconds = durationSeconds;
        this.notes = notes;
        this.completedAt = completedAt;
    }

    public static CopingLogDtoBuilder builder() {
        return new CopingLogDtoBuilder();
    }

    public static class CopingLogDtoBuilder {
        private Long id;
        private Long strategyId;
        private String strategyTitle;
        private String category;
        private Integer preStressRating;
        private Integer postStressRating;
        private Integer stressReduction;
        private Integer durationSeconds;
        private String notes;
        private LocalDateTime completedAt;

        public CopingLogDtoBuilder id(Long id) { this.id = id; return this; }
        public CopingLogDtoBuilder strategyId(Long strategyId) { this.strategyId = strategyId; return this; }
        public CopingLogDtoBuilder strategyTitle(String strategyTitle) { this.strategyTitle = strategyTitle; return this; }
        public CopingLogDtoBuilder category(String category) { this.category = category; return this; }
        public CopingLogDtoBuilder preStressRating(Integer preStressRating) { this.preStressRating = preStressRating; return this; }
        public CopingLogDtoBuilder postStressRating(Integer postStressRating) { this.postStressRating = postStressRating; return this; }
        public CopingLogDtoBuilder stressReduction(Integer stressReduction) { this.stressReduction = stressReduction; return this; }
        public CopingLogDtoBuilder durationSeconds(Integer durationSeconds) { this.durationSeconds = durationSeconds; return this; }
        public CopingLogDtoBuilder notes(String notes) { this.notes = notes; return this; }
        public CopingLogDtoBuilder completedAt(LocalDateTime completedAt) { this.completedAt = completedAt; return this; }

        public CopingLogDto build() {
            return new CopingLogDto(id, strategyId, strategyTitle, category, preStressRating, postStressRating, stressReduction, durationSeconds, notes, completedAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStrategyId() { return strategyId; }
    public void setStrategyId(Long strategyId) { this.strategyId = strategyId; }

    public String getStrategyTitle() { return strategyTitle; }
    public void setStrategyTitle(String strategyTitle) { this.strategyTitle = strategyTitle; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Integer getPreStressRating() { return preStressRating; }
    public void setPreStressRating(Integer preStressRating) { this.preStressRating = preStressRating; }

    public Integer getPostStressRating() { return postStressRating; }
    public void setPostStressRating(Integer postStressRating) { this.postStressRating = postStressRating; }

    public Integer getStressReduction() { return stressReduction; }
    public void setStressReduction(Integer stressReduction) { this.stressReduction = stressReduction; }

    public Integer getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(Integer durationSeconds) { this.durationSeconds = durationSeconds; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
}
