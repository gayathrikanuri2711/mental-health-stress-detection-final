package com.mentalhealth.detection.service;

import com.mentalhealth.detection.dto.assessment.BaselineReportResponse;
import com.mentalhealth.detection.dto.assessment.QuestionnaireRequest;
import com.mentalhealth.detection.entity.BaselineAssessment;
import com.mentalhealth.detection.entity.StressLog;
import com.mentalhealth.detection.entity.User;
import com.mentalhealth.detection.repository.BaselineAssessmentRepository;
import com.mentalhealth.detection.repository.StressLogRepository;
import com.mentalhealth.detection.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionnaireService {

    @Autowired
    private BaselineAssessmentRepository assessmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StressLogRepository stressLogRepository;

    @Autowired
    private AuthService authService;

    @Transactional
    public BaselineReportResponse submitAssessment(QuestionnaireRequest request) {
        User user = authService.getCurrentUser();

        // 1. Calculate PSS-10 (Perceived Stress Scale) with reverse scoring on items 4, 5, 7, 8 (0-indexed: 3, 4, 6, 7)
        List<Integer> pss = request.getPssAnswers();
        int pssTotal = 0;
        for (int i = 0; i < pss.size(); i++) {
            int val = pss.get(i);
            if (i == 3 || i == 4 || i == 6 || i == 7) {
                pssTotal += (4 - val); // Reverse scoring
            } else {
                pssTotal += val;
            }
        }

        // 2. Calculate GAD-7 (General Anxiety Disorder)
        int gadTotal = 0;
        for (int val : request.getGadAnswers()) {
            gadTotal += val;
        }

        // 3. Normalize PSS (0-40) and GAD (0-21) to 100-point scale
        double pssPercent = (pssTotal / 40.0) * 100.0;
        double gadPercent = (gadTotal / 21.0) * 100.0;

        // 4. Factor in lifestyle metrics
        double lifestylePenalty = 0.0;
        // Sleep penalty: less than 7 hours adds stress
        if (request.getSleepHours() < 6.0) lifestylePenalty += 10.0;
        else if (request.getSleepHours() < 7.0) lifestylePenalty += 5.0;

        // Workload penalty: > 50 hours/week adds stress
        if (request.getWorkHours() > 55.0) lifestylePenalty += 10.0;
        else if (request.getWorkHours() > 45.0) lifestylePenalty += 5.0;

        // Exercise bonus/penalty
        if ("NONE".equalsIgnoreCase(request.getExerciseFrequency())) lifestylePenalty += 6.0;
        else if ("DAILY".equalsIgnoreCase(request.getExerciseFrequency())) lifestylePenalty -= 5.0;

        // 5. Total Weighted Baseline Stress Score (0 - 100)
        double rawScore = (pssPercent * 0.45) + (gadPercent * 0.40) + (lifestylePenalty * 0.15);
        double totalScore = Math.max(5.0, Math.min(98.0, rawScore));
        totalScore = Math.round(totalScore * 10.0) / 10.0;

        // Resilience Score inversely proportional to stress and boosted by exercise & sleep
        double resilienceScore = Math.max(10.0, Math.min(95.0, (100.0 - totalScore) * 0.85 + (request.getSleepHours() >= 7 ? 8.0 : 0.0)));
        resilienceScore = Math.round(resilienceScore * 10.0) / 10.0;

        // Categorize
        String stressCategory;
        if (totalScore <= 30.0) stressCategory = "LOW";
        else if (totalScore <= 60.0) stressCategory = "MODERATE";
        else if (totalScore <= 80.0) stressCategory = "HIGH";
        else stressCategory = "SEVERE";

        // Interpretations
        String pssInterp = pssTotal <= 13 ? "Low perceived stress" : (pssTotal <= 26 ? "Moderate perceived stress" : "High perceived stress");
        String gadInterp = gadTotal <= 4 ? "Minimal anxiety" : (gadTotal <= 9 ? "Mild anxiety" : (gadTotal <= 14 ? "Moderate anxiety" : "Severe anxiety"));

        // Vulnerability notes
        StringBuilder vulnNotes = new StringBuilder();
        if (request.getSleepHours() < 6.5) vulnNotes.append("Sleep deprivation observed. ");
        if (request.getWorkHours() > 48.0) vulnNotes.append("High workload intensity noted. ");
        if ("NONE".equalsIgnoreCase(request.getExerciseFrequency())) vulnNotes.append("Low physical activity detected. ");
        if (vulnNotes.length() == 0) vulnNotes.append("Healthy baseline lifestyle indicators maintained.");

        String triggersStr = (request.getPrimaryTriggers() != null && !request.getPrimaryTriggers().isEmpty())
                ? String.join(", ", request.getPrimaryTriggers())
                : "Work-life balance, Daily schedule";

        // 6. Save Assessment Entity
        BaselineAssessment assessment = BaselineAssessment.builder()
                .user(user)
                .totalScore(totalScore)
                .stressCategory(stressCategory)
                .resilienceScore(resilienceScore)
                .pssScore(pssTotal)
                .gadScore(gadTotal)
                .sleepHours(request.getSleepHours())
                .exerciseFrequency(request.getExerciseFrequency())
                .workHours(request.getWorkHours())
                .primaryTriggers(triggersStr)
                .vulnerabilityNotes(vulnNotes.toString())
                .createdAt(LocalDateTime.now())
                .build();
        assessment = assessmentRepository.save(assessment);

        // 7. Update User Profile with baseline
        user.setHasCompletedBaseline(true);
        user.setBaselineStressScore(totalScore);
        user.setBaselineCategory(stressCategory);
        userRepository.save(user);

        // 8. Log initial Stress entry for the dashboard
        StressLog log = StressLog.builder()
                .user(user)
                .stressScore(totalScore)
                .stressCategory(stressCategory)
                .sentiment(totalScore > 50 ? "NEGATIVE" : "POSITIVE")
                .triggerCategory(triggersStr)
                .source("QUESTIONNAIRE")
                .notes("Baseline Assessment completed")
                .loggedAt(LocalDateTime.now())
                .build();
        stressLogRepository.save(log);

        // 9. Generate personalized recommendations
        List<String> recommendations = new ArrayList<>();
        if (totalScore > 65.0) {
            recommendations.add("Incorporate daily 4-7-8 breathing sessions before high-pressure tasks.");
            recommendations.add("Establish a firm digital boundary 45 minutes before sleep to reduce nervous system arousal.");
            recommendations.add("Schedule 10-minute micro-breaks between work blocks using the Pomodoro technique.");
        } else if (totalScore > 35.0) {
            recommendations.add("Practice the 5-4-3-2-1 grounding technique whenever you feel physical tension.");
            recommendations.add("Maintain consistent sleep and wake-up times to reinforce circadian rhythm resilience.");
            recommendations.add("Engage in a 15-minute daily mindful walk or listen to soothing ambient audio.");
        } else {
            recommendations.add("Maintain your current healthy routines and log daily reflections with your companion.");
            recommendations.add("Practice intentional gratitude journaling to solidify positive mental resilience.");
        }

        return BaselineReportResponse.builder()
                .id(assessment.getId())
                .totalScore(totalScore)
                .stressCategory(stressCategory)
                .resilienceScore(resilienceScore)
                .pssScore(pssTotal)
                .pssInterpretation(pssInterp)
                .gadScore(gadTotal)
                .gadInterpretation(gadInterp)
                .sleepHours(request.getSleepHours())
                .exerciseFrequency(request.getExerciseFrequency())
                .workHours(request.getWorkHours())
                .primaryTriggers(request.getPrimaryTriggers())
                .vulnerabilityNotes(vulnNotes.toString())
                .personalizedKeyRecommendations(recommendations)
                .createdAt(assessment.getCreatedAt())
                .build();
    }

    public BaselineReportResponse getLatestBaselineReport() {
        User user = authService.getCurrentUser();
        BaselineAssessment assessment = assessmentRepository.findTopByUserOrderByCreatedAtDesc(user)
                .orElse(null);

        if (assessment == null) {
            return null;
        }

        List<String> triggers = assessment.getPrimaryTriggers() != null
                ? List.of(assessment.getPrimaryTriggers().split(",\\s*"))
                : List.of("General");

        List<String> recommendations = List.of(
                "Engage in daily companion check-ins to monitor stress fluctuation.",
                "Utilize Mode 3 targeted coping strategies during elevated stress periods.",
                "Maintain healthy sleep and hydration habits."
        );

        return BaselineReportResponse.builder()
                .id(assessment.getId())
                .totalScore(assessment.getTotalScore())
                .stressCategory(assessment.getStressCategory())
                .resilienceScore(assessment.getResilienceScore())
                .pssScore(assessment.getPssScore())
                .pssInterpretation(assessment.getPssScore() <= 13 ? "Low" : (assessment.getPssScore() <= 26 ? "Moderate" : "High"))
                .gadScore(assessment.getGadScore())
                .gadInterpretation(assessment.getGadScore() <= 4 ? "Minimal" : (assessment.getGadScore() <= 9 ? "Mild" : "Moderate to High"))
                .sleepHours(assessment.getSleepHours())
                .exerciseFrequency(assessment.getExerciseFrequency())
                .workHours(assessment.getWorkHours())
                .primaryTriggers(triggers)
                .vulnerabilityNotes(assessment.getVulnerabilityNotes())
                .personalizedKeyRecommendations(recommendations)
                .createdAt(assessment.getCreatedAt())
                .build();
    }
}
