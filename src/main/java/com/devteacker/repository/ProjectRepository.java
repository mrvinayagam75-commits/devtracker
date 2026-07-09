package com.devteacker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.devteacker.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}
