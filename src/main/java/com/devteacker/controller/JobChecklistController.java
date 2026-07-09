package com.devteacker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.devteacker.entity.JobChecklist;
import com.devteacker.repository.JobChecklistRepository;

@RestController
@RequestMapping("/checklist")
@CrossOrigin("*")
public class JobChecklistController {

    @Autowired
    private JobChecklistRepository jobChecklistRepository;

    @PostMapping
    public JobChecklist addTask(@RequestBody JobChecklist task) {
        return jobChecklistRepository.save(task);
    }

    @GetMapping
    public List<JobChecklist> getTasks() {
        return jobChecklistRepository.findAll();
    }

    @GetMapping("/{id}")
    public JobChecklist getTaskById(@PathVariable Long id) {
        return jobChecklistRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public JobChecklist updateTask(@PathVariable Long id, @RequestBody JobChecklist task) {
        JobChecklist oldTask = jobChecklistRepository.findById(id).orElse(null);

        if (oldTask != null) {
            oldTask.setTaskName(task.getTaskName());
            oldTask.setStatus(task.getStatus());
            return jobChecklistRepository.save(oldTask);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        jobChecklistRepository.deleteById(id);
        return "Checklist Task Deleted Successfully";
    }
}