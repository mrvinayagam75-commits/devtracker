package com.devteacker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.devteacker.entity.JobChecklist;

public interface JobChecklistRepository extends JpaRepository<JobChecklist, Long> {

}
