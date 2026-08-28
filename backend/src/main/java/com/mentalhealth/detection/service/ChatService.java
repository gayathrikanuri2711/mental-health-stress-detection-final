package com.mentalhealth.detection.service;

import com.mentalhealth.detection.dto.chat.*;
import com.mentalhealth.detection.entity.ChatMessage;
import com.mentalhealth.detection.entity.ChatSession;
import com.mentalhealth.detection.entity.StressLog;
import com.mentalhealth.detection.entity.User;
import com.mentalhealth.detection.repository.ChatMessageRepository;
import com.mentalhealth.detection.repository.ChatSessionRepository;
import com.mentalhealth.detection.repository.StressLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ChatService {

    @Autowired
    private ChatSessionRepository sessionRepository;

    @Autowired
    private ChatMessageRepository messageRepository;

    @Autowired
    private StressLogRepository stressLogRepository;

    @Autowired
    private MLClientService mlClientService;

    @Autowired
    private AdaptiveQuestionService adaptiveQuestionService;

    @Autowired
    private AuthService authService;

    @Transactional
    public AdaptiveChatResponse processUserMessage(SendMessageRequest request) {
        User user = authService.getCurrentUser();
        authService.updateStreak(user);

        // 1. Get or create active chat session
        ChatSession session;
        if (request.getSessionId() != null) {
            session = sessionRepository.findById(request.getSessionId())
                    .orElseThrow(() -> new IllegalArgumentException("Session not found with ID: " + request.getSessionId()));
        } else {
            session = sessionRepository.findTopByUserAndStatusOrderByStartedAtDesc(user, "ACTIVE")
                    .orElseGet(() -> createNewSession(user));
        }

        // 2. Perform ML / NLP Stress & Emotion Detection on user's message
        StressAnalysisResult analysis = mlClientService.predictStress(request.getMessage());

        String triggersStr = (analysis.getDetectedTriggers() != null && !analysis.getDetectedTriggers().isEmpty())
                ? String.join(", ", analysis.getDetectedTriggers())
                : "General Life Stress";

        // 3. Save User Chat Message
        ChatMessage userMsg = ChatMessage.builder()
                .session(session)
                .sender("USER")
                .messageText(request.getMessage())
                .stressScore(analysis.getStressScore())
                .stressCategory(analysis.getStressCategory())
                .sentiment(analysis.getSentiment())
                .sentimentScore(analysis.getSentimentScore())
                .detectedTriggers(triggersStr)
                .cognitiveDistortion(analysis.getCognitiveDistortion())
                .createdAt(LocalDateTime.now())
                .build();
        userMsg = messageRepository.save(userMsg);

        // 4. Log Stress entry for real-time dashboard updates
        StressLog stressLog = StressLog.builder()
                .user(user)
                .stressScore(analysis.getStressScore())
                .stressCategory(analysis.getStressCategory())
                .sentiment(analysis.getSentiment())
                .triggerCategory(triggersStr)
                .source("CHAT")
                .notes("Daily Companion Chat check-in")
                .loggedAt(LocalDateTime.now())
                .build();
        stressLogRepository.save(stressLog);

        // 5. Determine Adaptive Next Step & AI Companion Prompt
        int turnCount = messageRepository.findBySessionOrderByCreatedAtAsc(session).size();
        Map<String, Object> adaptiveData = adaptiveQuestionService.determineNextCompanionStep(
                analysis.getStressCategory(), analysis.getDetectedTriggers(), turnCount / 2 + 1);

        String aiPrompt = (String) adaptiveData.getOrDefault("prompt",
                "I am here with you. How are you feeling right now?");
        @SuppressWarnings("unchecked")
        List<String> suggestedReplies = (List<String>) adaptiveData.getOrDefault("suggestedReplies", Collections.emptyList());

        // 6. Save AI Response Message
        ChatMessage aiMsg = ChatMessage.builder()
                .session(session)
                .sender("AI")
                .messageText(aiPrompt)
                .stressScore(analysis.getStressScore())
                .stressCategory(analysis.getStressCategory())
                .sentiment("POSITIVE")
                .sentimentScore(0.5)
                .createdAt(LocalDateTime.now().plusSeconds(1))
                .build();
        aiMsg = messageRepository.save(aiMsg);

        // 7. Update Session Metrics
        updateSessionMetrics(session);

        // 8. Recommended Interventions list for Mode 3 shortcuts
        List<String> interventions = buildInterventionRecommendations(analysis.getStressCategory());

        return AdaptiveChatResponse.builder()
                .sessionId(session.getId())
                .userMessage(mapToDto(userMsg))
                .aiMessage(mapToDto(aiMsg))
                .analysis(analysis)
                .suggestedReplies(suggestedReplies)
                .recommendedInterventions(interventions)
                .build();
    }

    @Transactional
    public ChatSession createNewSession(User user) {
        ChatSession newSession = ChatSession.builder()
                .user(user)
                .sessionTitle("Companion Check-in (" + LocalDateTime.now().getMonth().toString().substring(0, 3) + " " + LocalDateTime.now().getDayOfMonth() + ")")
                .startedAt(LocalDateTime.now())
                .status("ACTIVE")
                .averageStressScore(20.0)
                .dominantEmotion("NEUTRAL")
                .build();
        newSession = sessionRepository.save(newSession);

        // Initial welcome companion greeting
        String greeting = "Hello " + user.getFullName().split(" ")[0] + "! I'm Serene, your daily wellness companion. How is your heart and mind feeling today?";
        ChatMessage initialGreeting = ChatMessage.builder()
                .session(newSession)
                .sender("AI")
                .messageText(greeting)
                .stressScore(15.0)
                .stressCategory("LOW")
                .sentiment("POSITIVE")
                .sentimentScore(0.6)
                .createdAt(LocalDateTime.now())
                .build();
        messageRepository.save(initialGreeting);

        return newSession;
    }

    public List<ChatSessionDto> getUserSessions() {
        User user = authService.getCurrentUser();
        return sessionRepository.findByUserOrderByStartedAtDesc(user).stream()
                .map(this::mapSessionToDto)
                .collect(Collectors.toList());
    }

    public ChatSessionDto getSessionById(Long sessionId) {
        ChatSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found"));
        return mapSessionToDto(session);
    }

    @Transactional
    public ChatSessionDto startNewSessionForCurrentUser() {
        User user = authService.getCurrentUser();
        // Complete older active sessions
        sessionRepository.findTopByUserAndStatusOrderByStartedAtDesc(user, "ACTIVE")
                .ifPresent(s -> {
                    s.setStatus("COMPLETED");
                    s.setEndedAt(LocalDateTime.now());
                    sessionRepository.save(s);
                });

        ChatSession session = createNewSession(user);
        return mapSessionToDto(session);
    }

    private void updateSessionMetrics(ChatSession session) {
        List<ChatMessage> messages = messageRepository.findBySessionOrderByCreatedAtAsc(session);
        List<ChatMessage> userMessages = messages.stream()
                .filter(m -> "USER".equals(m.getSender()))
                .collect(Collectors.toList());

        if (!userMessages.isEmpty()) {
            double avg = userMessages.stream().mapToDouble(ChatMessage::getStressScore).average().orElse(0.0);
            session.setAverageStressScore(Math.round(avg * 10.0) / 10.0);

            // Find dominant sentiment
            long negCount = userMessages.stream().filter(m -> "NEGATIVE".equals(m.getSentiment())).count();
            long posCount = userMessages.stream().filter(m -> "POSITIVE".equals(m.getSentiment())).count();
            if (negCount > posCount) {
                session.setDominantEmotion("STRESSED");
            } else if (posCount > negCount) {
                session.setDominantEmotion("CALM");
            } else {
                session.setDominantEmotion("BALANCED");
            }
            sessionRepository.save(session);
        }
    }

    private List<String> buildInterventionRecommendations(String stressCategory) {
        List<String> list = new ArrayList<>();
        if ("SEVERE".equalsIgnoreCase(stressCategory)) {
            list.add("4-7-8 Deep Breathing Exercise");
            list.add("Emergency Crisis Support Helpline");
            list.add("5-4-3-2-1 Sensory Grounding");
        } else if ("HIGH".equalsIgnoreCase(stressCategory)) {
            list.add("4-7-8 Deep Breathing Exercise");
            list.add("5-4-3-2-1 Sensory Grounding");
            list.add("Calming Forest Soundscape");
        } else if ("MODERATE".equalsIgnoreCase(stressCategory)) {
            list.add("5-4-3-2-1 Sensory Grounding");
            list.add("Ocean Waves Ambient Audio");
            list.add("Box Breathing Focus");
        } else {
            list.add("Gratitude Journaling");
            list.add("Rainfall Mindfulness Soundscape");
        }
        return list;
    }

    private ChatMessageDto mapToDto(ChatMessage m) {
        return ChatMessageDto.builder()
                .id(m.getId())
                .sessionId(m.getSession().getId())
                .sender(m.getSender())
                .messageText(m.getMessageText())
                .stressScore(m.getStressScore())
                .stressCategory(m.getStressCategory())
                .sentiment(m.getSentiment())
                .sentimentScore(m.getSentimentScore())
                .detectedTriggers(m.getDetectedTriggers())
                .cognitiveDistortion(m.getCognitiveDistortion())
                .createdAt(m.getCreatedAt())
                .build();
    }

    private ChatSessionDto mapSessionToDto(ChatSession s) {
        List<ChatMessageDto> msgs = messageRepository.findBySessionOrderByCreatedAtAsc(s).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());

        return ChatSessionDto.builder()
                .id(s.getId())
                .sessionTitle(s.getSessionTitle())
                .startedAt(s.getStartedAt())
                .endedAt(s.getEndedAt())
                .averageStressScore(s.getAverageStressScore())
                .dominantEmotion(s.getDominantEmotion())
                .status(s.getStatus())
                .messages(msgs)
                .build();
    }
}
