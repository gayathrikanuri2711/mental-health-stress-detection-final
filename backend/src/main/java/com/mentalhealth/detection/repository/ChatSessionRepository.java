package com.mentalhealth.detection.repository;

import com.mentalhealth.detection.entity.ChatSession;
import com.mentalhealth.detection.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChatSessionRepository extends JpaRepository<ChatSession, Long> {
    List<ChatSession> findByUserOrderByStartedAtDesc(User user);
    Optional<ChatSession> findTopByUserAndStatusOrderByStartedAtDesc(User user, String status);
}
