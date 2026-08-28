package com.mentalhealth.detection.service;

import com.mentalhealth.detection.dto.notification.CreateNotificationRequest;
import com.mentalhealth.detection.dto.notification.InAppNotificationDto;
import com.mentalhealth.detection.dto.notification.NotificationSettingDto;
import com.mentalhealth.detection.entity.InAppNotification;
import com.mentalhealth.detection.entity.NotificationSetting;
import com.mentalhealth.detection.entity.User;
import com.mentalhealth.detection.repository.InAppNotificationRepository;
import com.mentalhealth.detection.repository.NotificationSettingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    @Autowired
    private NotificationSettingRepository settingRepository;

    @Autowired
    private InAppNotificationRepository notificationRepository;

    @Autowired
    private AuthService authService;

    public NotificationSettingDto getNotificationSettings() {
        User user = authService.getCurrentUser();
        NotificationSetting setting = settingRepository.findByUser(user)
                .orElseGet(() -> {
                    NotificationSetting newSet = NotificationSetting.builder()
                            .user(user)
                            .enableDailyReminders(true)
                            .reminderTime("09:00")
                            .enablePushNotifications(true)
                            .enableStreakAlerts(true)
                            .enableAffirmations(true)
                            .build();
                    return settingRepository.save(newSet);
                });

        return NotificationSettingDto.builder()
                .enableDailyReminders(setting.getEnableDailyReminders())
                .reminderTime(setting.getReminderTime())
                .enablePushNotifications(setting.getEnablePushNotifications())
                .enableStreakAlerts(setting.getEnableStreakAlerts())
                .enableAffirmations(setting.getEnableAffirmations())
                .fcmToken(setting.getFcmToken())
                .build();
    }

    @Transactional
    public NotificationSettingDto updateNotificationSettings(NotificationSettingDto dto) {
        User user = authService.getCurrentUser();
        NotificationSetting setting = settingRepository.findByUser(user)
                .orElseGet(() -> NotificationSetting.builder().user(user).build());

        if (dto.getEnableDailyReminders() != null) setting.setEnableDailyReminders(dto.getEnableDailyReminders());
        if (dto.getReminderTime() != null) setting.setReminderTime(dto.getReminderTime());
        if (dto.getEnablePushNotifications() != null) setting.setEnablePushNotifications(dto.getEnablePushNotifications());
        if (dto.getEnableStreakAlerts() != null) setting.setEnableStreakAlerts(dto.getEnableStreakAlerts());
        if (dto.getEnableAffirmations() != null) setting.setEnableAffirmations(dto.getEnableAffirmations());
        if (dto.getFcmToken() != null) setting.setFcmToken(dto.getFcmToken());

        setting = settingRepository.save(setting);

        return NotificationSettingDto.builder()
                .enableDailyReminders(setting.getEnableDailyReminders())
                .reminderTime(setting.getReminderTime())
                .enablePushNotifications(setting.getEnablePushNotifications())
                .enableStreakAlerts(setting.getEnableStreakAlerts())
                .enableAffirmations(setting.getEnableAffirmations())
                .fcmToken(setting.getFcmToken())
                .build();
    }

    public List<InAppNotificationDto> getUserNotifications() {
        User user = authService.getCurrentUser();
        return notificationRepository.findByUserOrderByCreatedAtDesc(user).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public Long getUnreadCount() {
        User user = authService.getCurrentUser();
        return notificationRepository.countByUserAndIsReadFalse(user);
    }

    @Transactional
    public void markAsRead(Long notificationId) {
        notificationRepository.findById(notificationId).ifPresent(n -> {
            n.setIsRead(true);
            notificationRepository.save(n);
        });
    }

    @Transactional
    public void markAllAsRead() {
        User user = authService.getCurrentUser();
        List<InAppNotification> unread = notificationRepository.findByUserAndIsReadFalseOrderByCreatedAtDesc(user);
        for (InAppNotification n : unread) {
            n.setIsRead(true);
        }
        notificationRepository.saveAll(unread);
    }

    @Transactional
    public InAppNotificationDto createNotificationForUser(User user, CreateNotificationRequest req) {
        InAppNotification notif = InAppNotification.builder()
                .user(user)
                .title(req.getTitle())
                .message(req.getMessage())
                .type(req.getType() != null ? req.getType() : "CHECK_IN")
                .isRead(false)
                .createdAt(LocalDateTime.now())
                .build();
        notif = notificationRepository.save(notif);
        return mapToDto(notif);
    }

    private InAppNotificationDto mapToDto(InAppNotification n) {
        return InAppNotificationDto.builder()
                .id(n.getId())
                .title(n.getTitle())
                .message(n.getMessage())
                .type(n.getType())
                .isRead(n.getIsRead())
                .createdAt(n.getCreatedAt())
                .build();
    }
}
