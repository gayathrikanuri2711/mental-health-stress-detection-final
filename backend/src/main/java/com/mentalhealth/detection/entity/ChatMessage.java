package com.mentalhealth.detection.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chat_messages")
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    private ChatSession session;

    @Column(nullable = false, length = 20)
    private String sender; // "USER" or "AI"

    @Column(nullable = false, columnDefinition = "TEXT")
    private String messageText;

    private Double stressScore = 0.0;

    @Column(length = 50)
    private String stressCategory = "LOW";

    @Column(length = 30)
    private String sentiment = "NEUTRAL";

    private Double sentimentScore = 0.0;

    @Column(length = 255)
    private String detectedTriggers;

    @Column(length = 100)
    private String cognitiveDistortion;

    private LocalDateTime createdAt = LocalDateTime.now();

    public ChatMessage() {}

    public ChatMessage(Long id, ChatSession session, String sender, String messageText, Double stressScore,
                       String stressCategory, String sentiment, Double sentimentScore,
                       String detectedTriggers, String cognitiveDistortion, LocalDateTime createdAt) {
        this.id = id;
        this.session = session;
        this.sender = sender;
        this.messageText = messageText;
        this.stressScore = stressScore != null ? stressScore : 0.0;
        this.stressCategory = stressCategory != null ? stressCategory : "LOW";
        this.sentiment = sentiment != null ? sentiment : "NEUTRAL";
        this.sentimentScore = sentimentScore != null ? sentimentScore : 0.0;
        this.detectedTriggers = detectedTriggers;
        this.cognitiveDistortion = cognitiveDistortion;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public static ChatMessageBuilder builder() {
        return new ChatMessageBuilder();
    }

    public static class ChatMessageBuilder {
        private Long id;
        private ChatSession session;
        private String sender;
        private String messageText;
        private Double stressScore = 0.0;
        private String stressCategory = "LOW";
        private String sentiment = "NEUTRAL";
        private Double sentimentScore = 0.0;
        private String detectedTriggers;
        private String cognitiveDistortion;
        private LocalDateTime createdAt = LocalDateTime.now();

        public ChatMessageBuilder id(Long id) { this.id = id; return this; }
        public ChatMessageBuilder session(ChatSession session) { this.session = session; return this; }
        public ChatMessageBuilder sender(String sender) { this.sender = sender; return this; }
        public ChatMessageBuilder messageText(String messageText) { this.messageText = messageText; return this; }
        public ChatMessageBuilder stressScore(Double stressScore) { this.stressScore = stressScore; return this; }
        public ChatMessageBuilder stressCategory(String stressCategory) { this.stressCategory = stressCategory; return this; }
        public ChatMessageBuilder sentiment(String sentiment) { this.sentiment = sentiment; return this; }
        public ChatMessageBuilder sentimentScore(Double sentimentScore) { this.sentimentScore = sentimentScore; return this; }
        public ChatMessageBuilder detectedTriggers(String detectedTriggers) { this.detectedTriggers = detectedTriggers; return this; }
        public ChatMessageBuilder cognitiveDistortion(String cognitiveDistortion) { this.cognitiveDistortion = cognitiveDistortion; return this; }
        public ChatMessageBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public ChatMessage build() {
            return new ChatMessage(id, session, sender, messageText, stressScore, stressCategory, sentiment, sentimentScore, detectedTriggers, cognitiveDistortion, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public ChatSession getSession() { return session; }
    public void setSession(ChatSession session) { this.session = session; }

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
