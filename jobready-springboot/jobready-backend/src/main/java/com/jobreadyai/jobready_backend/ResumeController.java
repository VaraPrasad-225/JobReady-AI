
package com.jobreadyai.jobready_backend;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resumes")
@CrossOrigin(origins = "*")
public class ResumeController {

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;

    public ResumeController(
            ResumeRepository resumeRepository,
            UserRepository userRepository) {

        this.resumeRepository = resumeRepository;
        this.userRepository = userRepository;
    }

    // SAVE OR UPDATE RESUME
    @PostMapping("/{userId}")
    public ResponseEntity<?> saveResume(
            @PathVariable Long userId,
            @RequestBody Resume resume) {

        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User user = userOptional.get();

        List<Resume> resumes = resumeRepository.findByUserId(userId);

        Resume existingResume = resumes.stream()
                .max(Comparator.comparing(Resume::getId))
                .orElse(new Resume());

        existingResume.setUser(user);
        existingResume.setFullName(resume.getFullName());
        existingResume.setEmail(resume.getEmail());
        existingResume.setPhone(resume.getPhone());
        existingResume.setObjective(resume.getObjective());
        existingResume.setEducation(resume.getEducation());
        existingResume.setSkills(resume.getSkills());
        existingResume.setProjects(resume.getProjects());
        existingResume.setExperience(resume.getExperience());

        Resume savedResume = resumeRepository.save(existingResume);

        Map<String, Object> result = new HashMap<>();
        result.put("message", "Resume saved successfully");
        result.put("id", savedResume.getId());

        return ResponseEntity.ok(result);
    }

    // LOAD LATEST RESUME
    @GetMapping("/{userId}")
    public ResponseEntity<?> getResumes(
            @PathVariable Long userId) {

        List<Resume> resumes = resumeRepository.findByUserId(userId);

        if (resumes.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyMap());
        }

        Resume resume = resumes.stream()
                .max(Comparator.comparing(Resume::getId))
                .get();

        Map<String, Object> result = new HashMap<>();

        result.put("id", resume.getId());
        result.put("fullName", resume.getFullName());
        result.put("email", resume.getEmail());
        result.put("phone", resume.getPhone());
        result.put("objective", resume.getObjective());
        result.put("education", resume.getEducation());
        result.put("skills", resume.getSkills());
        result.put("projects", resume.getProjects());
        result.put("experience", resume.getExperience());

        return ResponseEntity.ok(result);
    }
}
