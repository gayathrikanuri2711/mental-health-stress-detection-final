package com.mentalhealth.detection.repository;

import com.mentalhealth.detection.entity.StressLog;
import com.mentalhealth.detection.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface StressLogRepository extends JpaRepository<StressLog, Long> {
    List<StressLog> findByUserOrderByLoggedAtDesc(User user);
    
    Optional<StressLog> findTopByUserOrderByLoggedAtDesc(User user);

    @Query("SELECT s FROM StressLog s WHERE s.user = :user AND s.loggedAt >= :since ORDER BY s.loggedAt ASC")
    List<StressLog> findRecentLogsByUser(@Param("user") User user, @Param("since") LocalDateTime since);

    @Query("SELECT AVG(s.stressScore) FROM StressLog s WHERE s.user = :user AND s.loggedAt >= :since")
    Double getAverageStressScoreSince(@Param("user") User user, @Param("since") LocalDateTime since);
}
