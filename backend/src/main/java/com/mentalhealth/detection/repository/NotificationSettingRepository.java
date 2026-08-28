package com.mentalhealth.detection.repository;

import com.mentalhealth.detection.entity.NotificationSetting;
import com.mentalhealth.detection.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface NotificationSettingRepository extends JpaRepository<NotificationSetting, Long> {
    Optional<NotificationSetting> findByUser(User user);
}
