package com.mentalhealth.detection.dto.dashboard;

import java.util.ArrayList;
import java.util.List;

public class DashboardMetricsResponse {
    private Double currentStressScore;
    private String currentStressCategory;
    private Double sevenDayAverageScore;
    private Double baselineStressScore;
    private String baselineCategory;
    private Double stressChangeFromBaseline;
    private Integer streakCount;
    private Long totalCheckIns;
    private Long totalCopingExercisesCompleted;
    private Double averageStressReductionPoints;
    private List<StressTrendDto> trendData = new ArrayList<>();
    private List<TriggerBreakdownDto> triggerBreakdown = new ArrayList<>();
    private String weeklyInsight;
    private String recommendedFocus;

    public DashboardMetricsResponse() {}

    public DashboardMetricsResponse(Double currentStressScore, String currentStressCategory,
                                    Double sevenDayAverageScore, Double baselineStressScore,
                                    String baselineCategory, Double stressChangeFromBaseline,
                                    Integer streakCount, Long totalCheckIns,
                                    Long totalCopingExercisesCompleted, Double averageStressReductionPoints,
                                    List<StressTrendDto> trendData, List<TriggerBreakdownDto> triggerBreakdown,
                                    String weeklyInsight, String recommendedFocus) {
        this.currentStressScore = currentStressScore;
        this.currentStressCategory = currentStressCategory;
        this.sevenDayAverageScore = sevenDayAverageScore;
        this.baselineStressScore = baselineStressScore;
        this.baselineCategory = baselineCategory;
        this.stressChangeFromBaseline = stressChangeFromBaseline;
        this.streakCount = streakCount;
        this.totalCheckIns = totalCheckIns;
        this.totalCopingExercisesCompleted = totalCopingExercisesCompleted;
        this.averageStressReductionPoints = averageStressReductionPoints;
        this.trendData = trendData != null ? trendData : new ArrayList<>();
        this.triggerBreakdown = triggerBreakdown != null ? triggerBreakdown : new ArrayList<>();
        this.weeklyInsight = weeklyInsight;
        this.recommendedFocus = recommendedFocus;
    }

    public static DashboardMetricsResponseBuilder builder() {
        return new DashboardMetricsResponseBuilder();
    }

    public static class DashboardMetricsResponseBuilder {
        private Double currentStressScore;
        private String currentStressCategory;
        private Double sevenDayAverageScore;
        private Double baselineStressScore;
        private String baselineCategory;
        private Double stressChangeFromBaseline;
        private Integer streakCount;
        private Long totalCheckIns;
        private Long totalCopingExercisesCompleted;
        private Double averageStressReductionPoints;
        private List<StressTrendDto> trendData = new ArrayList<>();
        private List<TriggerBreakdownDto> triggerBreakdown = new ArrayList<>();
        private String weeklyInsight;
        private String recommendedFocus;

        public DashboardMetricsResponseBuilder currentStressScore(Double currentStressScore) { this.currentStressScore = currentStressScore; return this; }
        public DashboardMetricsResponseBuilder currentStressCategory(String currentStressCategory) { this.currentStressCategory = currentStressCategory; return this; }
        public DashboardMetricsResponseBuilder sevenDayAverageScore(Double sevenDayAverageScore) { this.sevenDayAverageScore = sevenDayAverageScore; return this; }
        public DashboardMetricsResponseBuilder baselineStressScore(Double baselineStressScore) { this.baselineStressScore = baselineStressScore; return this; }
        public DashboardMetricsResponseBuilder baselineCategory(String baselineCategory) { this.baselineCategory = baselineCategory; return this; }
        public DashboardMetricsResponseBuilder stressChangeFromBaseline(Double stressChangeFromBaseline) { this.stressChangeFromBaseline = stressChangeFromBaseline; return this; }
        public DashboardMetricsResponseBuilder streakCount(Integer streakCount) { this.streakCount = streakCount; return this; }
        public DashboardMetricsResponseBuilder totalCheckIns(Long totalCheckIns) { this.totalCheckIns = totalCheckIns; return this; }
        public DashboardMetricsResponseBuilder totalCopingExercisesCompleted(Long totalCopingExercisesCompleted) { this.totalCopingExercisesCompleted = totalCopingExercisesCompleted; return this; }
        public DashboardMetricsResponseBuilder averageStressReductionPoints(Double averageStressReductionPoints) { this.averageStressReductionPoints = averageStressReductionPoints; return this; }
        public DashboardMetricsResponseBuilder trendData(List<StressTrendDto> trendData) { this.trendData = trendData; return this; }
        public DashboardMetricsResponseBuilder triggerBreakdown(List<TriggerBreakdownDto> triggerBreakdown) { this.triggerBreakdown = triggerBreakdown; return this; }
        public DashboardMetricsResponseBuilder weeklyInsight(String weeklyInsight) { this.weeklyInsight = weeklyInsight; return this; }
        public DashboardMetricsResponseBuilder recommendedFocus(String recommendedFocus) { this.recommendedFocus = recommendedFocus; return this; }

        public DashboardMetricsResponse build() {
            return new DashboardMetricsResponse(currentStressScore, currentStressCategory, sevenDayAverageScore, baselineStressScore, baselineCategory, stressChangeFromBaseline, streakCount, totalCheckIns, totalCopingExercisesCompleted, averageStressReductionPoints, trendData, triggerBreakdown, weeklyInsight, recommendedFocus);
        }
    }

    public Double getCurrentStressScore() { return currentStressScore; }
    public void setCurrentStressScore(Double currentStressScore) { this.currentStressScore = currentStressScore; }

    public String getCurrentStressCategory() { return currentStressCategory; }
    public void setCurrentStressCategory(String currentStressCategory) { this.currentStressCategory = currentStressCategory; }

    public Double getSevenDayAverageScore() { return sevenDayAverageScore; }
    public void setSevenDayAverageScore(Double sevenDayAverageScore) { this.sevenDayAverageScore = sevenDayAverageScore; }

    public Double getBaselineStressScore() { return baselineStressScore; }
    public void setBaselineStressScore(Double baselineStressScore) { this.baselineStressScore = baselineStressScore; }

    public String getBaselineCategory() { return baselineCategory; }
    public void setBaselineCategory(String baselineCategory) { this.baselineCategory = baselineCategory; }

    public Double getStressChangeFromBaseline() { return stressChangeFromBaseline; }
    public void setStressChangeFromBaseline(Double stressChangeFromBaseline) { this.stressChangeFromBaseline = stressChangeFromBaseline; }

    public Integer getStreakCount() { return streakCount; }
    public void setStreakCount(Integer streakCount) { this.streakCount = streakCount; }

    public Long getTotalCheckIns() { return totalCheckIns; }
    public void setTotalCheckIns(Long totalCheckIns) { this.totalCheckIns = totalCheckIns; }

    public Long getTotalCopingExercisesCompleted() { return totalCopingExercisesCompleted; }
    public void setTotalCopingExercisesCompleted(Long totalCopingExercisesCompleted) { this.totalCopingExercisesCompleted = totalCopingExercisesCompleted; }

    public Double getAverageStressReductionPoints() { return averageStressReductionPoints; }
    public void setAverageStressReductionPoints(Double averageStressReductionPoints) { this.averageStressReductionPoints = averageStressReductionPoints; }

    public List<StressTrendDto> getTrendData() { return trendData; }
    public void setTrendData(List<StressTrendDto> trendData) { this.trendData = trendData; }

    public List<TriggerBreakdownDto> getTriggerBreakdown() { return triggerBreakdown; }
    public void setTriggerBreakdown(List<TriggerBreakdownDto> triggerBreakdown) { this.triggerBreakdown = triggerBreakdown; }

    public String getWeeklyInsight() { return weeklyInsight; }
    public void setWeeklyInsight(String weeklyInsight) { this.weeklyInsight = weeklyInsight; }

    public String getRecommendedFocus() { return recommendedFocus; }
    public void setRecommendedFocus(String recommendedFocus) { this.recommendedFocus = recommendedFocus; }
}
