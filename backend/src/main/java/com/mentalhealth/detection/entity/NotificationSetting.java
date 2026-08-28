package com.mentalhealth.detection.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notification_settings")
public class NotificationSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private Boolean enableDailyReminders = true;

    @Column(length = 10)
    private String reminderTime = "09:00";

    private Boolean enablePushNotifications = true;

    private Boolean enableStreakAlerts = true;

    private Boolean enableAffirmations = true;

    @Column(length = 255)
    private String fcmToken;

    private LocalDateTime updatedAt = LocalDateTime.now();

    public NotificationSetting() {}

    public NotificationSetting(Long id, User user, Boolean enableDailyReminders, String reminderTime,
                               Boolean enablePushNotifications, Boolean enableStreakAlerts,
                               Boolean enableAffirmations, String fcmToken, LocalDateTime updatedAt) {
        this.id = id;
        this.user = user;
        this.enableDailyReminders = enableDailyReminders != null ? enableDailyReminders : true;
        this.reminderTime = reminderTime != null ? reminderTime : "09:00";
        this.enablePushNotifications = enablePushNotifications != null ? enablePushNotifications : true;
        this.enableStreakAlerts = enableStreakAlerts != null ? enableStreakAlerts : true;
        this.enableAffirmations = enableAffirmations != null ? enableAffirmations : true;
        this.fcmToken = fcmToken;
        this.updatedAt = updatedAt != null ? updatedAt : LocalDateTime.now();
    }

    public static NotificationSettingBuilder builder() {
        return new NotificationSettingBuilder();
    }

    public static class NotificationSettingBuilder {
        private Long id;
        private User user;
        private Boolean enableDailyReminders = true;
        private String reminderTime = "09:00";
        private Boolean enablePushNotifications = true;
        private Boolean enableStreakAlerts = true;
        private Boolean enableAffirmations = true;
        private String fcmToken;
        private LocalDateTime updatedAt = LocalDateTime.now();

        public NotificationSettingBuilder id(Long id) { this.id = id; return this; }
        public NotificationSettingBuilder user(User user) { this.user = user; return this; }
        public NotificationSettingBuilder enableDailyReminders(Boolean enableDailyReminders) { this.enableDailyReminders = enableDailyReminders; return this; }
        public NotificationSettingBuilder reminderTime(String reminderTime) { this.reminderTime = reminderTime; return this; }
        public NotificationSettingBuilder enablePushNotifications(Boolean enablePushNotifications) { this.enablePushNotifications = enablePushNotifications; return this; }
        public NotificationSettingBuilder enableStreakAlerts(Boolean enableStreakAlerts) { this.enableStreakAlerts = enableStreakAlerts; return this; }
        public NotificationSettingBuilder enableAffirmations(Boolean enableAffirmations) { this.enableAffirmations = enableAffirmations; return this; }
        public NotificationSettingBuilder fcmToken(String fcmToken) { this.fcmToken = fcmToken; return this; }
        public NotificationSettingBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public NotificationSetting build() {
            return new NotificationSetting(id, user, enableDailyReminders, reminderTime, enablePushNotifications, enableStreakAlerts, enableAffirmations, fcmToken, updatedAt);
        }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Boolean getEnableDailyReminders() { return enableDailyReminders; }
    public void setEnableDailyReminders(Boolean enableDailyReminders) { this.enableDailyReminders = enableDailyReminders; }

    public String getReminderTime() { return reminderTime; }
    public void setReminderTime(String reminderTime) { this.reminderTime = reminderTime; }

    public Boolean getEnablePushNotifications() { return enablePushNotifications; }
    public void setEnablePushNotifications(Boolean enablePushNotifications) { this.enablePushNotifications = enablePushNotifications; }

    public Boolean getEnableStreakAlerts() { return enableStreakAlerts; }
    public void setEnableStreakAlerts(Boolean enableStreakAlerts) { this.enableStreakAlerts = enableStreakAlerts; }

    public Boolean getEnableAffirmations() { return enableAffirmations; }
    public void setEnableAffirmations(Boolean enableAffirmations) { this.enableAffirmations = enableAffirmations; }

    public String getFcmToken() { return fcmToken; }
    public void setFcmToken(String fcmToken) { this.fcmToken = fcmToken; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
