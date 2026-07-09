package com.devteacker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.devteacker.entity.Resume;
import com.devteacker.repository.ResumeRepository;

@RestController
@RequestMapping("/resume")
@CrossOrigin("*")
public class ResumeController {

    @Autowired
    private ResumeRepository resumeRepository;

    @PostMapping
    public Resume addResume(@RequestBody Resume resume) {
        return resumeRepository.save(resume);
    }

    @GetMapping
    public List<Resume> getAllResume() {
        return resumeRepository.findAll();
    }

    @GetMapping("/{id}")
    public Resume getResumeById(@PathVariable Long id) {
        return resumeRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Resume updateResume(@PathVariable Long id, @RequestBody Resume resume) {

        Resume oldResume = resumeRepository.findById(id).orElse(null);

        if (oldResume != null) {
            oldResume.setCareerObjective(resume.getCareerObjective());
            oldResume.setEducation(resume.getEducation());
            oldResume.setSkills(resume.getSkills());
            oldResume.setExperience(resume.getExperience());
            oldResume.setProjects(resume.getProjects());

            return resumeRepository.save(oldResume);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteResume(@PathVariable Long id) {
        resumeRepository.deleteById(id);
        return "Resume Deleted Successfully";
    }
}