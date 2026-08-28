package com.mentalhealth.detection.dto.notification;

import jakarta.validation.constraints.NotBlank;

public class CreateNotificationRequest {
    @NotBlank
    private String title;

    @NotBlank
    private String message;

    private String type; // CHECK_IN, STREAK, AFFIRMATION, HIGH_STRESS_ALERT

    public CreateNotificationRequest() {}

    public CreateNotificationRequest(String title, String message, String type) {
        this.title = title;
        this.message = message;
        this.type = type;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
