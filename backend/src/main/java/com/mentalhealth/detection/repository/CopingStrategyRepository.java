package com.mentalhealth.detection.repository;

import com.mentalhealth.detection.entity.CopingStrategy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CopingStrategyRepository extends JpaRepository<CopingStrategy, Long> {
    List<CopingStrategy> findByTargetStressLevelOrTargetStressLevel(String targetStressLevel, String allLevel);
    List<CopingStrategy> findByCategory(String category);
}
