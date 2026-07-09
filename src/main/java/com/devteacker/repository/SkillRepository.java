package com.devteacker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.devteacker.entity.Skill;

public interface SkillRepository extends JpaRepository<Skill, Long> {

}
