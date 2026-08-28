package com.mentalhealth.detection.mlfallback;

import com.mentalhealth.detection.dto.chat.StressAnalysisResult;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class MLFallbackService {

    private static final Map<String, List<String>> TRIGGER_LEXICON = new LinkedHashMap<>();
    private static final Map<String, List<String>> DISTORTION_LEXICON = new LinkedHashMap<>();
    private static final Set<String> HIGH_STRESS_WORDS = new HashSet<>();
    private static final Set<String> MODERATE_STRESS_WORDS = new HashSet<>();
    private static final Set<String> POSITIVE_WORDS = new HashSet<>();

    static {
        // High Stress / Crisis Lexicon
        HIGH_STRESS_WORDS.addAll(Arrays.asList(
                "panic", "breakdown", "overwhelmed", "drowning", "suffocating", "crushed",
                "can't breathe", "tight chest", "spiraling", "hopeless", "terrified",
                "crying", "agony", "falling apart", "nightmare", "helpless", "exhausted",
                "burnout", "insomnia", "palpitations", "shaking", "trembling", "depressed"
        ));

        // Moderate Stress Lexicon
        MODERATE_STRESS_WORDS.addAll(Arrays.asList(
                "stressed", "anxious", "worried", "tense", "nervous", "tired", "deadline",
                "pressure", "workload", "hectic", "frustrated", "irritable", "fatigue",
                "headache", "stuck", "busy", "conflict", "argument", "struggling", "fear"
        ));

        // Positive & Calm Lexicon
        POSITIVE_WORDS.addAll(Arrays.asList(
                "calm", "peaceful", "happy", "relaxed", "serene", "grateful", "blessed",
                "rested", "energized", "optimistic", "productive", "confident", "joy",
                "wonderful", "great", "relieved", "motivated", "content", "clear", "refreshed"
        ));

        // Trigger mapping
        TRIGGER_LEXICON.put("Work & Burnout", Arrays.asList("work", "boss", "job", "career", "office", "manager", "deadline", "workload", "client", "meeting", "fired", "layoff", "promotion"));
        TRIGGER_LEXICON.put("Sleep & Fatigue", Arrays.asList("sleep", "insomnia", "tired", "exhausted", "fatigue", "drained", "nightmare", "awake", "restless", "grogginess"));
        TRIGGER_LEXICON.put("Relationships & Social", Arrays.asList("partner", "boyfriend", "girlfriend", "husband", "wife", "friend", "family", "parents", "fight", "breakup", "lonely", "isolated", "divorce"));
        TRIGGER_LEXICON.put("Health & Physical", Arrays.asList("headache", "chest", "pain", "stomach", "sick", "nauseous", "dizzy", "palpitation", "doctor", "illness", "tension"));
        TRIGGER_LEXICON.put("Academic & Exams", Arrays.asList("exam", "test", "grade", "assignment", "study", "university", "college", "school", "homework", "professor", "gpa"));
        TRIGGER_LEXICON.put("Financial Pressure", Arrays.asList("money", "rent", "debt", "bills", "loan", "salary", "broke", "expenses", "cost", "afford"));

        // Distortion mapping
        DISTORTION_LEXICON.put("Catastrophizing", Arrays.asList("everything is ruined", "worst thing ever", "it's over", "total failure", "falling apart", "complete disaster"));
        DISTORTION_LEXICON.put("All-or-Nothing Thinking", Arrays.asList("always", "never", "every single time", "nothing ever works", "completely useless"));
        DISTORTION_LEXICON.put("Emotional Reasoning", Arrays.asList("i feel like a failure", "it feels hopeless", "i just know something bad will happen"));
        DISTORTION_LEXICON.put("Overgeneralization", Arrays.asList("nobody cares", "no one understands", "everyone hates me", "i always mess up"));
    }

    public StressAnalysisResult analyzeStress(String text) {
        if (text == null || text.trim().isEmpty()) {
            return StressAnalysisResult.builder()
                    .stressScore(15.0)
                    .stressCategory("LOW")
                    .sentiment("NEUTRAL")
                    .sentimentScore(0.0)
                    .detectedTriggers(Collections.singletonList("General Life Stress"))
                    .confidence(0.90)
                    .build();
        }

        String lowerText = text.toLowerCase();
        String[] words = lowerText.split("\\W+");

        int highStressCount = 0;
        int modStressCount = 0;
        int posCount = 0;

        for (String w : words) {
            if (HIGH_STRESS_WORDS.contains(w)) highStressCount++;
            if (MODERATE_STRESS_WORDS.contains(w)) modStressCount++;
            if (POSITIVE_WORDS.contains(w)) posCount++;
        }

        // Detect triggers
        List<String> triggers = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : TRIGGER_LEXICON.entrySet()) {
            for (String kw : entry.getValue()) {
                if (lowerText.contains(kw)) {
                    triggers.add(entry.getKey());
                    break;
                }
            }
        }
        if (triggers.isEmpty()) {
            triggers.add("General Life Stress");
        }

        // Detect distortions
        String distortion = null;
        for (Map.Entry<String, List<String>> entry : DISTORTION_LEXICON.entrySet()) {
            for (String pattern : entry.getValue()) {
                if (lowerText.contains(pattern)) {
                    distortion = entry.getKey();
                    break;
                }
            }
            if (distortion != null) break;
        }

        // Calculate Sentiment
        String sentiment = "NEUTRAL";
        double sentimentScore = 0.0;
        int totalEmotionWords = posCount + highStressCount + modStressCount;
        if (totalEmotionWords > 0) {
            sentimentScore = (double) (posCount - (highStressCount * 2 + modStressCount)) / totalEmotionWords;
            sentimentScore = Math.max(-1.0, Math.min(1.0, sentimentScore));
            if (sentimentScore > 0.15) sentiment = "POSITIVE";
            else if (sentimentScore < -0.15) sentiment = "NEGATIVE";
        }

        // Calculate Stress Score (0 to 100)
        double baseScore = 20.0; // Baseline calm baseline
        baseScore += (highStressCount * 28.0);
        baseScore += (modStressCount * 14.0);
        baseScore -= (posCount * 18.0);

        if (distortion != null) {
            baseScore += 15.0;
        }

        double stressScore = Math.max(5.0, Math.min(98.0, baseScore));

        // Category mapping
        String category;
        if (stressScore <= 30.0) category = "LOW";
        else if (stressScore <= 65.0) category = "MODERATE";
        else if (stressScore <= 85.0) category = "HIGH";
        else category = "SEVERE";

        return StressAnalysisResult.builder()
                .stressScore(Math.round(stressScore * 10.0) / 10.0)
                .stressCategory(category)
                .sentiment(sentiment)
                .sentimentScore(Math.round(sentimentScore * 100.0) / 100.0)
                .detectedTriggers(triggers)
                .cognitiveDistortion(distortion)
                .confidence(0.92)
                .build();
    }

    public String generateAdaptivePrompt(String stressCategory, List<String> triggers, int turnCount) {
        String mainTrigger = (triggers != null && !triggers.isEmpty()) ? triggers.get(0) : "General Life Stress";

        if ("SEVERE".equalsIgnoreCase(stressCategory)) {
            String[] prompts = {
                    "I hear how much weight you are carrying right now, and I want you to know you are safe here. Let's take a slow, gentle breath together.",
                    "When everything feels like too much, we take it one moment at a time. Would you be open to trying our quick 4-7-8 calming breath exercise?",
                    "Please remember you don't have to carry this alone. Would you like me to open the Emergency Crisis Support resources for you?"
            };
            return prompts[Math.min(turnCount - 1, prompts.length - 1)];
        } else if ("HIGH".equalsIgnoreCase(stressCategory)) {
            if (mainTrigger.contains("Work")) {
                String[] prompts = {
                        "That sounds like an immense amount of pressure on your shoulders at work. When did you last give yourself permission to step away and take a real pause?",
                        "Work demands can push us past our limits. What is one task that could be postponed so you can catch your breath?",
                        "Remember that your well-being comes before any deadline. How is your body feeling right now?"
                };
                return prompts[Math.min(turnCount - 1, prompts.length - 1)];
            } else if (mainTrigger.contains("Sleep")) {
                String[] prompts = {
                        "Exhaustion makes everything feel heavier. What thoughts tend to race through your mind when you're trying to rest?",
                        "Let's focus on restorative care today. Could you set an intention to take a short screen-free pause?",
                        "Rest is a fundamental need. What would help your nervous system wind down?"
                };
                return prompts[Math.min(turnCount - 1, prompts.length - 1)];
            } else {
                String[] prompts = {
                        "I can sense how much this is weighing on you today. What feels like the most challenging part of this right now?",
                        "Let's slow things down together. If you could take just one tiny pressure off today, what would that be?",
                        "What is one small thing that usually brings you comfort when things feel heavy?"
                };
                return prompts[Math.min(turnCount - 1, prompts.length - 1)];
            }
        } else if ("MODERATE".equalsIgnoreCase(stressCategory)) {
            String[] prompts = {
                    "Thank you for sharing that with me. What has been occupying the biggest portion of your thoughts today?",
                    "On a scale of 1 to 10, how centered do you feel in your body right now?",
                    "What is one small intentional habit or boundary that could help ease your day?"
            };
            return prompts[Math.min(turnCount - 1, prompts.length - 1)];
        } else {
            String[] prompts = {
                    "It is wonderful to hear you are feeling balanced today! What contributed most to your positive mindset?",
                    "Cultivating calm and gratitude is a powerful practice. What is one moment from today you feel thankful for?",
                    "Keep nurturing this peaceful rhythm! Would you like to log a quick reflection or try a brief mindfulness soundscape?"
            };
            return prompts[Math.min(turnCount - 1, prompts.length - 1)];
        }
    }
}
