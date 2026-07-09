package com.devteacker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.devteacker.entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

}
