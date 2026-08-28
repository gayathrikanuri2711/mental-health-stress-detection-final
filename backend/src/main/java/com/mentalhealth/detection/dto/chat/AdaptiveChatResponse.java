package com.mentalhealth.detection.dto.chat;

import java.util.ArrayList;
import java.util.List;

public class AdaptiveChatResponse {
    private Long sessionId;
    private ChatMessageDto userMessage;
    private ChatMessageDto aiMessage;
    private StressAnalysisResult analysis;
    private List<String> suggestedReplies = new ArrayList<>();
    private List<String> recommendedInterventions = new ArrayList<>();

    public AdaptiveChatResponse() {}

    public AdaptiveChatResponse(Long sessionId, ChatMessageDto userMessage, ChatMessageDto aiMessage,
                                StressAnalysisResult analysis, List<String> suggestedReplies,
                                List<String> recommendedInterventions) {
        this.sessionId = sessionId;
        this.userMessage = userMessage;
        this.aiMessage = aiMessage;
        this.analysis = analysis;
        this.suggestedReplies = suggestedReplies != null ? suggestedReplies : new ArrayList<>();
        this.recommendedInterventions = recommendedInterventions != null ? recommendedInterventions : new ArrayList<>();
    }

    public static AdaptiveChatResponseBuilder builder() {
        return new AdaptiveChatResponseBuilder();
    }

    public static class AdaptiveChatResponseBuilder {
        private Long sessionId;
        private ChatMessageDto userMessage;
        private ChatMessageDto aiMessage;
        private StressAnalysisResult analysis;
        private List<String> suggestedReplies = new ArrayList<>();
        private List<String> recommendedInterventions = new ArrayList<>();

        public AdaptiveChatResponseBuilder sessionId(Long sessionId) { this.sessionId = sessionId; return this; }
        public AdaptiveChatResponseBuilder userMessage(ChatMessageDto userMessage) { this.userMessage = userMessage; return this; }
        public AdaptiveChatResponseBuilder aiMessage(ChatMessageDto aiMessage) { this.aiMessage = aiMessage; return this; }
        public AdaptiveChatResponseBuilder analysis(StressAnalysisResult analysis) { this.analysis = analysis; return this; }
        public AdaptiveChatResponseBuilder suggestedReplies(List<String> suggestedReplies) { this.suggestedReplies = suggestedReplies; return this; }
        public AdaptiveChatResponseBuilder recommendedInterventions(List<String> recommendedInterventions) { this.recommendedInterventions = recommendedInterventions; return this; }

        public AdaptiveChatResponse build() {
            return new AdaptiveChatResponse(sessionId, userMessage, aiMessage, analysis, suggestedReplies, recommendedInterventions);
        }
    }

    public Long getSessionId() { return sessionId; }
    public void setSessionId(Long sessionId) { this.sessionId = sessionId; }

    public ChatMessageDto getUserMessage() { return userMessage; }
    public void setUserMessage(ChatMessageDto userMessage) { this.userMessage = userMessage; }

    public ChatMessageDto getAiMessage() { return aiMessage; }
    public void setAiMessage(ChatMessageDto aiMessage) { this.aiMessage = aiMessage; }

    public StressAnalysisResult getAnalysis() { return analysis; }
    public void setAnalysis(StressAnalysisResult analysis) { this.analysis = analysis; }

    public List<String> getSuggestedReplies() { return suggestedReplies; }
    public void setSuggestedReplies(List<String> suggestedReplies) { this.suggestedReplies = suggestedReplies; }

    public List<String> getRecommendedInterventions() { return recommendedInterventions; }
    public void setRecommendedInterventions(List<String> recommendedInterventions) { this.recommendedInterventions = recommendedInterventions; }
}
