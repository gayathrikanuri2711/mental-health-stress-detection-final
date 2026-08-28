package com.mentalhealth.detection.dto.notification;

import java.time.LocalDateTime;

public class InAppNotificationDto {
    private Long id;
    private String title;
    private String message;
    private String type;
    private Boolean isRead;
    private LocalDateTime createdAt;

    public InAppNotificationDto() {}

    public InAppNotificationDto(Long id, String title, String message, String type, Boolean isRead, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.message = message;
        this.type = type;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public static InAppNotificationDtoBuilder builder() {
        return new InAppNotificationDtoBuilder();
    }

    public static class InAppNotificationDtoBuilder {
        private Long id;
        private String title;
        private String message;
        private String type;
        private Boolean isRead;
        private LocalDateTime createdAt;

        public InAppNotificationDtoBuilder id(Long id) { this.id = id; return this; }
        public InAppNotificationDtoBuilder title(String title) { this.title = title; return this; }
        public InAppNotificationDtoBuilder message(String message) { this.message = message; return this; }
        public InAppNotificationDtoBuilder type(String type) { this.type = type; return this; }
        public InAppNotificationDtoBuilder isRead(Boolean isRead) { this.isRead = isRead; return this; }
        public InAppNotificationDtoBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public InAppNotificationDto build() {
            return new InAppNotificationDto(id, title, message, type, isRead, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
