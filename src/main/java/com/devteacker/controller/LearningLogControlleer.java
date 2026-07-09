package com.devteacker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.devteacker.entity.LearningLog;
import com.devteacker.repository.LearningLogRepository;

@RestController
@RequestMapping("/logs")
@CrossOrigin("*")
public class LearningLogControlleer {

    @Autowired
    private LearningLogRepository learningLogRepository;

    @PostMapping
    public LearningLog addLog(@RequestBody LearningLog log) {
        return learningLogRepository.save(log);
    }

    @GetMapping
    public List<LearningLog> getLogs() {
        return learningLogRepository.findAll();
    }

    @GetMapping("/{id}")
    public LearningLog getLogById(@PathVariable Long id) {
        return learningLogRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public LearningLog updateLog(@PathVariable Long id, @RequestBody LearningLog log) {

        LearningLog oldLog = learningLogRepository.findById(id).orElse(null);

        if (oldLog != null) {
            oldLog.setTopic(log.getTopic());
            oldLog.setDescription(log.getDescription());
            oldLog.setDate(log.getDate());

            return learningLogRepository.save(oldLog);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteLog(@PathVariable Long id) {
        learningLogRepository.deleteById(id);
        return "Learning Log Deleted Successfully";
    }
}