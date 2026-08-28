package com.mentalhealth.detection.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "chat_sessions")
public class ChatSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(length = 150)
    private String sessionTitle = "Daily Companion Check-in";

    private LocalDateTime startedAt = LocalDateTime.now();

    private LocalDateTime endedAt;

    private Double averageStressScore = 0.0;

    @Column(length = 50)
    private String dominantEmotion = "NEUTRAL";

    @Column(length = 30)
    private String status = "ACTIVE";

    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ChatMessage> messages = new ArrayList<>();

    public ChatSession() {}

    public ChatSession(Long id, User user, String sessionTitle, LocalDateTime startedAt,
                       LocalDateTime endedAt, Double averageStressScore, String dominantEmotion,
                       String status, List<ChatMessage> messages) {
        this.id = id;
        this.user = user;
        this.sessionTitle = sessionTitle != null ? sessionTitle : "Daily Companion Check-in";
        this.startedAt = startedAt != null ? startedAt : LocalDateTime.now();
        this.endedAt = endedAt;
        this.averageStressScore = averageStressScore != null ? averageStressScore : 0.0;
        this.dominantEmotion = dominantEmotion != null ? dominantEmotion : "NEUTRAL";
        this.status = status != null ? status : "ACTIVE";
        this.messages = messages != null ? messages : new ArrayList<>();
    }

    public static ChatSessionBuilder builder() {
        return new ChatSessionBuilder();
    }

    public static class ChatSessionBuilder {
        private Long id;
        private User user;
        private String sessionTitle = "Daily Companion Check-in";
        private LocalDateTime startedAt = LocalDateTime.now();
        private LocalDateTime endedAt;
        private Double averageStressScore = 0.0;
        private String dominantEmotion = "NEUTRAL";
        private String status = "ACTIVE";
        private List<ChatMessage> messages = new ArrayList<>();

        public ChatSessionBuilder id(Long id) { this.id = id; return this; }
        public ChatSessionBuilder user(User user) { this.user = user; return this; }
        public ChatSessionBuilder sessionTitle(String sessionTitle) { this.sessionTitle = sessionTitle; return this; }
        public ChatSessionBuilder startedAt(LocalDateTime startedAt) { this.startedAt = startedAt; return this; }
        public ChatSessionBuilder endedAt(LocalDateTime endedAt) { this.endedAt = endedAt; return this; }
        public ChatSessionBuilder averageStressScore(Double averageStressScore) { this.averageStressScore = averageStressScore; return this; }
        public ChatSessionBuilder dominantEmotion(String dominantEmotion) { this.dominantEmotion = dominantEmotion; return this; }
        public ChatSessionBuilder status(String status) { this.status = status; return this; }
        public ChatSessionBuilder messages(List<ChatMessage> messages) { this.messages = messages; return this; }

        public ChatSession build() {
            return new ChatSession(id, user, sessionTitle, startedAt, endedAt, averageStressScore, dominantEmotion, status, messages);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getSessionTitle() { return sessionTitle; }
    public void setSessionTitle(String sessionTitle) { this.sessionTitle = sessionTitle; }

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }

    public LocalDateTime getEndedAt() { return endedAt; }
    public void setEndedAt(LocalDateTime endedAt) { this.endedAt = endedAt; }

    public Double getAverageStressScore() { return averageStressScore; }
    public void setAverageStressScore(Double averageStressScore) { this.averageStressScore = averageStressScore; }

    public String getDominantEmotion() { return dominantEmotion; }
    public void setDominantEmotion(String dominantEmotion) { this.dominantEmotion = dominantEmotion; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public List<ChatMessage> getMessages() { return messages; }
    public void setMessages(List<ChatMessage> messages) { this.messages = messages; }
}
