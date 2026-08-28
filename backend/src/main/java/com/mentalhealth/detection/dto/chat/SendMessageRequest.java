package com.mentalhealth.detection.dto.chat;

import jakarta.validation.constraints.NotBlank;

public class SendMessageRequest {
    private Long sessionId;

    @NotBlank(message = "Message text is required")
    private String message;

    public SendMessageRequest() {}
    public SendMessageRequest(Long sessionId, String message) {
        this.sessionId = sessionId;
        this.message = message;
    }

    public Long getSessionId() { return sessionId; }
    public void setSessionId(Long sessionId) { this.sessionId = sessionId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
