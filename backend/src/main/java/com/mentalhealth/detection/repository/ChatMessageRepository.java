package com.mentalhealth.detection.repository;

import com.mentalhealth.detection.entity.ChatMessage;
import com.mentalhealth.detection.entity.ChatSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findBySessionOrderByCreatedAtAsc(ChatSession session);
    List<ChatMessage> findTop10BySessionOrderByCreatedAtDesc(ChatSession session);
}
