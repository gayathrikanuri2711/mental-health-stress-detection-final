package com.mentalhealth.detection.dto.chat;

import java.time.LocalDateTime;
import java.util.List;

public class ChatSessionDto {
    private Long id;
    private String sessionTitle;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private Double averageStressScore;
    private String dominantEmotion;
    private String status;
    private List<ChatMessageDto> messages;

    public ChatSessionDto() {}

    public ChatSessionDto(Long id, String sessionTitle, LocalDateTime startedAt, LocalDateTime endedAt,
                          Double averageStressScore, String dominantEmotion, String status, List<ChatMessageDto> messages) {
        this.id = id;
        this.sessionTitle = sessionTitle;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
        this.averageStressScore = averageStressScore;
        this.dominantEmotion = dominantEmotion;
        this.status = status;
        this.messages = messages;
    }

    public static ChatSessionDtoBuilder builder() {
        return new ChatSessionDtoBuilder();
    }

    public static class ChatSessionDtoBuilder {
        private Long id;
        private String sessionTitle;
        private LocalDateTime startedAt;
        private LocalDateTime endedAt;
        private Double averageStressScore;
        private String dominantEmotion;
        private String status;
        private List<ChatMessageDto> messages;

        public ChatSessionDtoBuilder id(Long id) { this.id = id; return this; }
        public ChatSessionDtoBuilder sessionTitle(String sessionTitle) { this.sessionTitle = sessionTitle; return this; }
        public ChatSessionDtoBuilder startedAt(LocalDateTime startedAt) { this.startedAt = startedAt; return this; }
        public ChatSessionDtoBuilder endedAt(LocalDateTime endedAt) { this.endedAt = endedAt; return this; }
        public ChatSessionDtoBuilder averageStressScore(Double averageStressScore) { this.averageStressScore = averageStressScore; return this; }
        public ChatSessionDtoBuilder dominantEmotion(String dominantEmotion) { this.dominantEmotion = dominantEmotion; return this; }
        public ChatSessionDtoBuilder status(String status) { this.status = status; return this; }
        public ChatSessionDtoBuilder messages(List<ChatMessageDto> messages) { this.messages = messages; return this; }

        public ChatSessionDto build() {
            return new ChatSessionDto(id, sessionTitle, startedAt, endedAt, averageStressScore, dominantEmotion, status, messages);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public List<ChatMessageDto> getMessages() { return messages; }
    public void setMessages(List<ChatMessageDto> messages) { this.messages = messages; }
}
