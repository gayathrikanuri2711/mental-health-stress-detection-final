package com.mentalhealth.detection.service;

import com.mentalhealth.detection.dto.dashboard.DashboardMetricsResponse;
import com.mentalhealth.detection.dto.dashboard.StressTrendDto;
import com.mentalhealth.detection.dto.dashboard.TriggerBreakdownDto;
import com.mentalhealth.detection.entity.CopingLog;
import com.mentalhealth.detection.entity.StressLog;
import com.mentalhealth.detection.entity.User;
import com.mentalhealth.detection.repository.CopingLogRepository;
import com.mentalhealth.detection.repository.StressLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private StressLogRepository stressLogRepository;

    @Autowired
    private CopingLogRepository copingLogRepository;

    @Autowired
    private AuthService authService;

    public DashboardMetricsResponse getDashboardMetrics() {
        User user = authService.getCurrentUser();

        // 1. Latest Stress Log
        StressLog latestLog = stressLogRepository.findTopByUserOrderByLoggedAtDesc(user).orElse(null);
        double currentStress = (latestLog != null) ? latestLog.getStressScore() : (user.getBaselineStressScore() > 0 ? user.getBaselineStressScore() : 25.0);
        String currentCategory = (latestLog != null) ? latestLog.getStressCategory() : (user.getBaselineCategory() != null ? user.getBaselineCategory() : "LOW");

        // 2. 7-Day Average Score
        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);
        Double avg7Day = stressLogRepository.getAverageStressScoreSince(user, sevenDaysAgo);
        if (avg7Day == null) avg7Day = currentStress;
        avg7Day = Math.round(avg7Day * 10.0) / 10.0;

        // 3. Baseline comparison
        double baselineScore = (user.getBaselineStressScore() != null) ? user.getBaselineStressScore() : 0.0;
        double stressChange = (baselineScore > 0) ? Math.round((currentStress - baselineScore) * 10.0) / 10.0 : 0.0;

        // 4. Coping Logs & Stress Reduction Metrics
        List<CopingLog> copingLogs = copingLogRepository.findByUserOrderByCompletedAtDesc(user);
        long totalCoping = copingLogs.size();
        double avgReduction = copingLogs.stream()
                .mapToInt(l -> Math.max(0, l.getPreStressRating() - l.getPostStressRating()))
                .average()
                .orElse(0.0);
        avgReduction = Math.round(avgReduction * 10.0) / 10.0;

        // 5. Total check-ins
        List<StressLog> allLogs = stressLogRepository.findByUserOrderByLoggedAtDesc(user);
        long totalCheckIns = allLogs.size();

        // 6. Trend Timeline (Recent 15 data points)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, HH:mm");
        List<StressTrendDto> trendData = allLogs.stream()
                .sorted(Comparator.comparing(StressLog::getLoggedAt))
                .map(l -> StressTrendDto.builder()
                        .date(l.getLoggedAt().format(formatter))
                        .stressScore(l.getStressScore())
                        .stressCategory(l.getStressCategory())
                        .sentiment(l.getSentiment())
                        .build())
                .collect(Collectors.toList());

        // If no logs yet, supply default placeholder point
        if (trendData.isEmpty()) {
            trendData.add(StressTrendDto.builder()
                    .date(LocalDateTime.now().format(formatter))
                    .stressScore(currentStress)
                    .stressCategory(currentCategory)
                    .sentiment("CALM")
                    .build());
        }

        // 7. Trigger Breakdown
        Map<String, Long> triggerCounts = new HashMap<>();
        for (StressLog l : allLogs) {
            String tr = l.getTriggerCategory();
            if (tr != null && !tr.isBlank()) {
                String[] parts = tr.split(",\\s*");
                for (String p : parts) {
                    triggerCounts.put(p, triggerCounts.getOrDefault(p, 0L) + 1);
                }
            }
        }
        long sumTriggers = triggerCounts.values().stream().mapToLong(Long::longValue).sum();
        List<TriggerBreakdownDto> breakdown = triggerCounts.entrySet().stream()
                .map(e -> TriggerBreakdownDto.builder()
                        .trigger(e.getKey())
                        .count(e.getValue())
                        .percentage(sumTriggers > 0 ? Math.round((e.getValue() * 100.0 / sumTriggers) * 10.0) / 10.0 : 0.0)
                        .build())
                .sorted(Comparator.comparing(TriggerBreakdownDto::getCount).reversed())
                .collect(Collectors.toList());

        // 8. Weekly Insight Formulation
        String weeklyInsight;
        String recommendedFocus;

        if (currentStress <= 30.0) {
            weeklyInsight = "Your nervous system has maintained high stability this week. Your resilience score reflects steady baseline balance.";
            recommendedFocus = "Gratitude journaling & sustaining restorative sleep patterns.";
        } else if (currentStress <= 65.0) {
            weeklyInsight = "Mild to moderate cognitive workload detected. Regular micro-breaks and breath pacing will help prevent accumulation.";
            recommendedFocus = "5-4-3-2-1 Sensory Grounding & Pomodoro work intervals.";
        } else {
            weeklyInsight = "Elevated emotional stress detected over recent sessions. Prioritize de-escalation and soothing sensory regulation.";
            recommendedFocus = "4-7-8 Breathing, screen-free evenings, and reaching out to supportive contacts.";
        }

        return DashboardMetricsResponse.builder()
                .currentStressScore(currentStress)
                .currentStressCategory(currentCategory)
                .sevenDayAverageScore(avg7Day)
                .baselineStressScore(baselineScore)
                .baselineCategory(user.getBaselineCategory())
                .stressChangeFromBaseline(stressChange)
                .streakCount(user.getStreakCount())
                .totalCheckIns(totalCheckIns)
                .totalCopingExercisesCompleted(totalCoping)
                .averageStressReductionPoints(avgReduction)
                .trendData(trendData)
                .triggerBreakdown(breakdown)
                .weeklyInsight(weeklyInsight)
                .recommendedFocus(recommendedFocus)
                .build();
    }
}
