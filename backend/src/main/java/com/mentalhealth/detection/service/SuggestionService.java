package com.mentalhealth.detection.service;

import com.mentalhealth.detection.dto.suggestion.CopingLogDto;
import com.mentalhealth.detection.dto.suggestion.CopingStrategyDto;
import com.mentalhealth.detection.dto.suggestion.LogCopingRequest;
import com.mentalhealth.detection.entity.CopingLog;
import com.mentalhealth.detection.entity.CopingStrategy;
import com.mentalhealth.detection.entity.StressLog;
import com.mentalhealth.detection.entity.User;
import com.mentalhealth.detection.repository.CopingLogRepository;
import com.mentalhealth.detection.repository.CopingStrategyRepository;
import com.mentalhealth.detection.repository.StressLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SuggestionService {

    @Autowired
    private CopingStrategyRepository strategyRepository;

    @Autowired
    private CopingLogRepository logRepository;

    @Autowired
    private StressLogRepository stressLogRepository;

    @Autowired
    private AuthService authService;

    public List<CopingStrategyDto> getAllStrategies() {
        return strategyRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<CopingStrategyDto> getStrategiesByStressLevel(String level) {
        if (level == null || level.isBlank()) {
            User user = authService.getCurrentUser();
            StressLog latest = stressLogRepository.findTopByUserOrderByLoggedAtDesc(user).orElse(null);
            level = (latest != null) ? latest.getStressCategory() : "MODERATE";
        }

        String targetLevel = level.toUpperCase();
        return strategyRepository.findByTargetStressLevelOrTargetStressLevel(targetLevel, "ALL").stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<CopingStrategyDto> getStrategiesByCategory(String category) {
        return strategyRepository.findByCategory(category.toUpperCase()).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public CopingLogDto logStrategyCompletion(LogCopingRequest request) {
        User user = authService.getCurrentUser();
        authService.updateStreak(user);

        CopingStrategy strategy = strategyRepository.findById(request.getStrategyId())
                .orElseThrow(() -> new IllegalArgumentException("Strategy not found with ID: " + request.getStrategyId()));

        CopingLog log = CopingLog.builder()
                .user(user)
                .strategy(strategy)
                .preStressRating(request.getPreStressRating())
                .postStressRating(request.getPostStressRating())
                .durationSeconds(request.getDurationSeconds() != null ? request.getDurationSeconds() : strategy.getDurationMinutes() * 60)
                .notes(request.getNotes())
                .completedAt(LocalDateTime.now())
                .build();

        log = logRepository.save(log);

        // Also record updated stress point in StressLog
        double newEstimatedScore = Math.max(5.0, Math.min(95.0, request.getPostStressRating() * 10.0));
        String newCat = newEstimatedScore <= 30 ? "LOW" : (newEstimatedScore <= 60 ? "MODERATE" : "HIGH");

        StressLog postExerciseLog = StressLog.builder()
                .user(user)
                .stressScore(newEstimatedScore)
                .stressCategory(newCat)
                .sentiment("POSITIVE")
                .triggerCategory("Post-Coping Recovery")
                .source("COPING_EXERCISE")
                .notes("Completed " + strategy.getTitle())
                .loggedAt(LocalDateTime.now())
                .build();
        stressLogRepository.save(postExerciseLog);

        return mapLogToDto(log);
    }

    public List<CopingLogDto> getUserCopingHistory() {
        User user = authService.getCurrentUser();
        return logRepository.findByUserOrderByCompletedAtDesc(user).stream()
                .map(this::mapLogToDto)
                .collect(Collectors.toList());
    }

    private CopingStrategyDto mapToDto(CopingStrategy s) {
        return CopingStrategyDto.builder()
                .id(s.getId())
                .title(s.getTitle())
                .category(s.getCategory())
                .targetStressLevel(s.getTargetStressLevel())
                .durationMinutes(s.getDurationMinutes())
                .description(s.getDescription())
                .instructions(s.getInstructions())
                .iconName(s.getIconName())
                .colorScheme(s.getColorScheme())
                .isInteractive(s.getIsInteractive())
                .interactiveToolType(s.getInteractiveToolType())
                .build();
    }

    private CopingLogDto mapLogToDto(CopingLog l) {
        int reduction = l.getPreStressRating() - l.getPostStressRating();
        return CopingLogDto.builder()
                .id(l.getId())
                .strategyId(l.getStrategy().getId())
                .strategyTitle(l.getStrategy().getTitle())
                .category(l.getStrategy().getCategory())
                .preStressRating(l.getPreStressRating())
                .postStressRating(l.getPostStressRating())
                .stressReduction(Math.max(0, reduction))
                .durationSeconds(l.getDurationSeconds())
                .notes(l.getNotes())
                .completedAt(l.getCompletedAt())
                .build();
    }
}
