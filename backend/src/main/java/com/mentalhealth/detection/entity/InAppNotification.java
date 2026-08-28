package com.mentalhealth.detection.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "in_app_notifications")
public class InAppNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(length = 50)
    private String type = "CHECK_IN"; // CHECK_IN, STREAK, AFFIRMATION, HIGH_STRESS_ALERT

    private Boolean isRead = false;

    private LocalDateTime createdAt = LocalDateTime.now();

    public InAppNotification() {}

    public InAppNotification(Long id, User user, String title, String message, String type,
                             Boolean isRead, LocalDateTime createdAt) {
        this.id = id;
        this.user = user;
        this.title = title;
        this.message = message;
        this.type = type != null ? type : "CHECK_IN";
        this.isRead = isRead != null ? isRead : false;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public static InAppNotificationBuilder builder() {
        return new InAppNotificationBuilder();
    }

    public static class InAppNotificationBuilder {
        private Long id;
        private User user;
        private String title;
        private String message;
        private String type = "CHECK_IN";
        private Boolean isRead = false;
        private LocalDateTime createdAt = LocalDateTime.now();

        public InAppNotificationBuilder id(Long id) { this.id = id; return this; }
        public InAppNotificationBuilder user(User user) { this.user = user; return this; }
        public InAppNotificationBuilder title(String title) { this.title = title; return this; }
        public InAppNotificationBuilder message(String message) { this.message = message; return this; }
        public InAppNotificationBuilder type(String type) { this.type = type; return this; }
        public InAppNotificationBuilder isRead(Boolean isRead) { this.isRead = isRead; return this; }
        public InAppNotificationBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public InAppNotification build() {
            return new InAppNotification(id, user, title, message, type, isRead, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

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
