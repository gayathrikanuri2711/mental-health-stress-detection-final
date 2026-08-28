package com.mentalhealth.detection.dto.notification;

public class NotificationSettingDto {
    private Boolean enableDailyReminders;
    private String reminderTime;
    private Boolean enablePushNotifications;
    private Boolean enableStreakAlerts;
    private Boolean enableAffirmations;
    private String fcmToken;

    public NotificationSettingDto() {}

    public NotificationSettingDto(Boolean enableDailyReminders, String reminderTime,
                                  Boolean enablePushNotifications, Boolean enableStreakAlerts,
                                  Boolean enableAffirmations, String fcmToken) {
        this.enableDailyReminders = enableDailyReminders;
        this.reminderTime = reminderTime;
        this.enablePushNotifications = enablePushNotifications;
        this.enableStreakAlerts = enableStreakAlerts;
        this.enableAffirmations = enableAffirmations;
        this.fcmToken = fcmToken;
    }

    public static NotificationSettingDtoBuilder builder() {
        return new NotificationSettingDtoBuilder();
    }

    public static class NotificationSettingDtoBuilder {
        private Boolean enableDailyReminders;
        private String reminderTime;
        private Boolean enablePushNotifications;
        private Boolean enableStreakAlerts;
        private Boolean enableAffirmations;
        private String fcmToken;

        public NotificationSettingDtoBuilder enableDailyReminders(Boolean enableDailyReminders) { this.enableDailyReminders = enableDailyReminders; return this; }
        public NotificationSettingDtoBuilder reminderTime(String reminderTime) { this.reminderTime = reminderTime; return this; }
        public NotificationSettingDtoBuilder enablePushNotifications(Boolean enablePushNotifications) { this.enablePushNotifications = enablePushNotifications; return this; }
        public NotificationSettingDtoBuilder enableStreakAlerts(Boolean enableStreakAlerts) { this.enableStreakAlerts = enableStreakAlerts; return this; }
        public NotificationSettingDtoBuilder enableAffirmations(Boolean enableAffirmations) { this.enableAffirmations = enableAffirmations; return this; }
        public NotificationSettingDtoBuilder fcmToken(String fcmToken) { this.fcmToken = fcmToken; return this; }

        public NotificationSettingDto build() {
            return new NotificationSettingDto(enableDailyReminders, reminderTime, enablePushNotifications, enableStreakAlerts, enableAffirmations, fcmToken);
        }
    }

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
}
