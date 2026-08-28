package com.mentalhealth.detection.repository;

import com.mentalhealth.detection.entity.CopingLog;
import com.mentalhealth.detection.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CopingLogRepository extends JpaRepository<CopingLog, Long> {
    List<CopingLog> findByUserOrderByCompletedAtDesc(User user);
    Long countByUser(User user);
}
