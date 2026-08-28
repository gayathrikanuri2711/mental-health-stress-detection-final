package com.mentalhealth.detection.repository;

import com.mentalhealth.detection.entity.BaselineAssessment;
import com.mentalhealth.detection.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BaselineAssessmentRepository extends JpaRepository<BaselineAssessment, Long> {
    Optional<BaselineAssessment> findTopByUserOrderByCreatedAtDesc(User user);
    List<BaselineAssessment> findByUserOrderByCreatedAtDesc(User user);
}
