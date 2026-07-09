package com.devteacker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.devteacker.entity.LearningLog;

public interface LearningLogRepository extends JpaRepository<LearningLog, Long> {

}
