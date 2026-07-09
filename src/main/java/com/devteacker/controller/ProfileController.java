package com.devteacker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.devteacker.entity.Profile;
import com.devteacker.repository.ProfileRepository;

@RestController
@RequestMapping("/profiles")
@CrossOrigin("*")
public class ProfileController {

    @Autowired
    private ProfileRepository profileRepository;

    @PostMapping
    public Profile addProfile(@RequestBody Profile profile) {
        return profileRepository.save(profile);
    }

    @GetMapping
    public List<Profile> getProfiles() {
        return profileRepository.findAll();
    }

    @GetMapping("/{id}")
    public Profile getProfileById(@PathVariable Long id) {
        return profileRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Profile updateProfile(@PathVariable Long id, @RequestBody Profile profile) {

        Profile oldProfile = profileRepository.findById(id).orElse(null);

        if (oldProfile != null) {
            oldProfile.setFullName(profile.getFullName());
            oldProfile.setEducation(profile.getEducation());
            oldProfile.setPhone(profile.getPhone());
            oldProfile.setGithub(profile.getGithub());
            oldProfile.setLinkedin(profile.getLinkedin());

            return profileRepository.save(oldProfile);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteProfile(@PathVariable Long id) {
        profileRepository.deleteById(id);
        return "Profile Deleted Successfully";
    }
}