package com.mentalhealth.detection.controller;

import com.mentalhealth.detection.dto.chat.AdaptiveChatResponse;
import com.mentalhealth.detection.dto.chat.ChatSessionDto;
import com.mentalhealth.detection.dto.chat.SendMessageRequest;
import com.mentalhealth.detection.service.ChatService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/send")
    public ResponseEntity<AdaptiveChatResponse> sendMessage(@Valid @RequestBody SendMessageRequest request) {
        AdaptiveChatResponse response = chatService.processUserMessage(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/sessions")
    public ResponseEntity<List<ChatSessionDto>> getSessions() {
        return ResponseEntity.ok(chatService.getUserSessions());
    }

    @GetMapping("/sessions/{sessionId}")
    public ResponseEntity<ChatSessionDto> getSession(@PathVariable Long sessionId) {
        return ResponseEntity.ok(chatService.getSessionById(sessionId));
    }

    @PostMapping("/sessions/new")
    public ResponseEntity<ChatSessionDto> startNewSession() {
        return ResponseEntity.ok(chatService.startNewSessionForCurrentUser());
    }
}
