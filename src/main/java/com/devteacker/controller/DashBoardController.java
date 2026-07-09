package com.devteacker.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devteacker.repository.ProfileRepository;
import com.devteacker.repository.ProjectRepository;
import com.devteacker.repository.SkillRepository;
import com.devteacker.repository.LearningLogRepository;

@RestController
public class DashBoardController {

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private LearningLogRepository learningLogRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private ProfileRepository profileRepository;

    @GetMapping("/dashboard")
    public Map<String, Long> getDashboardCounts() {

        Map<String, Long> dashboard = new HashMap<>();

        dashboard.put("Total Skills", skillRepository.count());
        dashboard.put("Total Learning Logs", learningLogRepository.count());
        dashboard.put("Total Projects", projectRepository.count());
        dashboard.put("Total Profiles", profileRepository.count());

        return dashboard;
    }
}
