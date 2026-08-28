package com.mentalhealth.detection.dto.chat;

import java.time.LocalDateTime;

public class ChatMessageDto {
    private Long id;
    private Long sessionId;
    private String sender; // USER or AI
    private String messageText;
    private Double stressScore;
    private String stressCategory;
    private String sentiment;
    private Double sentimentScore;
    private String detectedTriggers;
    private String cognitiveDistortion;
    private LocalDateTime createdAt;

    public ChatMessageDto() {}

    public ChatMessageDto(Long id, Long sessionId, String sender, String messageText, Double stressScore,
                          String stressCategory, String sentiment, Double sentimentScore,
                          String detectedTriggers, String cognitiveDistortion, LocalDateTime createdAt) {
        this.id = id;
        this.sessionId = sessionId;
        this.sender = sender;
        this.messageText = messageText;
        this.stressScore = stressScore;
        this.stressCategory = stressCategory;
        this.sentiment = sentiment;
        this.sentimentScore = sentimentScore;
        this.detectedTriggers = detectedTriggers;
        this.cognitiveDistortion = cognitiveDistortion;
        this.createdAt = createdAt;
    }

    public static ChatMessageDtoBuilder builder() {
        return new ChatMessageDtoBuilder();
    }

    public static class ChatMessageDtoBuilder {
        private Long id;
        private Long sessionId;
        private String sender;
        private String messageText;
        private Double stressScore;
        private String stressCategory;
        private String sentiment;
        private Double sentimentScore;
        private String detectedTriggers;
        private String cognitiveDistortion;
        private LocalDateTime createdAt;

        public ChatMessageDtoBuilder id(Long id) { this.id = id; return this; }
        public ChatMessageDtoBuilder sessionId(Long sessionId) { this.sessionId = sessionId; return this; }
        public ChatMessageDtoBuilder sender(String sender) { this.sender = sender; return this; }
        public ChatMessageDtoBuilder messageText(String messageText) { this.messageText = messageText; return this; }
        public ChatMessageDtoBuilder stressScore(Double stressScore) { this.stressScore = stressScore; return this; }
        public ChatMessageDtoBuilder stressCategory(String stressCategory) { this.stressCategory = stressCategory; return this; }
        public ChatMessageDtoBuilder sentiment(String sentiment) { this.sentiment = sentiment; return this; }
        public ChatMessageDtoBuilder sentimentScore(Double sentimentScore) { this.sentimentScore = sentimentScore; return this; }
        public ChatMessageDtoBuilder detectedTriggers(String detectedTriggers) { this.detectedTriggers = detectedTriggers; return this; }
        public ChatMessageDtoBuilder cognitiveDistortion(String cognitiveDistortion) { this.cognitiveDistortion = cognitiveDistortion; return this; }
        public ChatMessageDtoBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public ChatMessageDto build() {
            return new ChatMessageDto(id, sessionId, sender, messageText, stressScore, stressCategory, sentiment, sentimentScore, detectedTriggers, cognitiveDistortion, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSessionId() { return sessionId; }
    public void setSessionId(Long sessionId) { this.sessionId = sessionId; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getMessageText() { return messageText; }
    public void setMessageText(String messageText) { this.messageText = messageText; }

    public Double getStressScore() { return stressScore; }
    public void setStressScore(Double stressScore) { this.stressScore = stressScore; }

    public String getStressCategory() { return stressCategory; }
    public void setStressCategory(String stressCategory) { this.stressCategory = stressCategory; }

    public String getSentiment() { return sentiment; }
    public void setSentiment(String sentiment) { this.sentiment = sentiment; }

    public Double getSentimentScore() { return sentimentScore; }
    public void setSentimentScore(Double sentimentScore) { this.sentimentScore = sentimentScore; }

    public String getDetectedTriggers() { return detectedTriggers; }
    public void setDetectedTriggers(String detectedTriggers) { this.detectedTriggers = detectedTriggers; }

    public String getCognitiveDistortion() { return cognitiveDistortion; }
    public void setCognitiveDistortion(String cognitiveDistortion) { this.cognitiveDistortion = cognitiveDistortion; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
