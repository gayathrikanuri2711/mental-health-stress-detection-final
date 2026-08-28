package com.mentalhealth.detection.repository;

import com.mentalhealth.detection.entity.InAppNotification;
import com.mentalhealth.detection.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InAppNotificationRepository extends JpaRepository<InAppNotification, Long> {
    List<InAppNotification> findByUserOrderByCreatedAtDesc(User user);
    List<InAppNotification> findByUserAndIsReadFalseOrderByCreatedAtDesc(User user);
    Long countByUserAndIsReadFalse(User user);
}
