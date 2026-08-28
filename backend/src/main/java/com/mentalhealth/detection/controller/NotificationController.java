package com.mentalhealth.detection.controller;

import com.mentalhealth.detection.dto.notification.InAppNotificationDto;
import com.mentalhealth.detection.dto.notification.NotificationSettingDto;
import com.mentalhealth.detection.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/settings")
    public ResponseEntity<NotificationSettingDto> getSettings() {
        return ResponseEntity.ok(notificationService.getNotificationSettings());
    }

    @PutMapping("/settings")
    public ResponseEntity<NotificationSettingDto> updateSettings(@RequestBody NotificationSettingDto dto) {
        return ResponseEntity.ok(notificationService.updateNotificationSettings(dto));
    }

    @GetMapping
    public ResponseEntity<List<InAppNotificationDto>> getNotifications() {
        return ResponseEntity.ok(notificationService.getUserNotifications());
    }

    @GetMapping("/unread-count")
    public ResponseEntity<Map<String, Long>> getUnreadCount() {
        return ResponseEntity.ok(Collections.singletonMap("unreadCount", notificationService.getUnreadCount()));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<Void> markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/read-all")
    public ResponseEntity<Void> markAllAsRead() {
        notificationService.markAllAsRead();
        return ResponseEntity.ok().build();
    }
}
