package com.devteacker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.devteacker.entity.Project;
import com.devteacker.repository.ProjectRepository;

@RestController
@RequestMapping("/projects")
@CrossOrigin("*")
public class ProjectController {

    @Autowired
    private ProjectRepository projectRepository;

    // Add Project
    @PostMapping
    public Project addProject(@RequestBody Project project) {
        return projectRepository.save(project);
    }

    // View All Projects
    @GetMapping
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // View Project By ID
    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return projectRepository.findById(id).orElse(null);
    }

    // Update Project
    @PutMapping("/{id}")
    public Project updateProject(@PathVariable Long id, @RequestBody Project project) {

        Project oldProject = projectRepository.findById(id).orElse(null);

        if (oldProject != null) {
            oldProject.setProjectName(project.getProjectName());
            oldProject.setTechnology(project.getTechnology());
            oldProject.setStatus(project.getStatus());

            return projectRepository.save(oldProject);
        }

        return null;
    }

    // Delete Project
    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {
        projectRepository.deleteById(id);
        return "Project Deleted Successfully";
    }
    
}