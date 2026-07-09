package com.devteacker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.devteacker.entity.Skill;
import com.devteacker.repository.SkillRepository;

@RestController
@RequestMapping("/skills")
@CrossOrigin("*")
public class SkillController {

    @Autowired
    private SkillRepository skillRepository;

    @PostMapping
    public Skill addSkill(@RequestBody Skill skill) {
        return skillRepository.save(skill);
    }

    @GetMapping
    public List<Skill> getSkills() {
        return skillRepository.findAll();
    }

    @GetMapping("/{id}")
    public Skill getSkillById(@PathVariable Long id) {
        return skillRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Skill updateSkill(@PathVariable Long id, @RequestBody Skill skill) {
        Skill oldSkill = skillRepository.findById(id).orElse(null);

        if (oldSkill != null) {
            oldSkill.setSkillName(skill.getSkillName());
            oldSkill.setLevel(skill.getLevel());
            return skillRepository.save(oldSkill);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteSkill(@PathVariable Long id) {
        skillRepository.deleteById(id);
        return "Skill Deleted Successfully";
    }
}