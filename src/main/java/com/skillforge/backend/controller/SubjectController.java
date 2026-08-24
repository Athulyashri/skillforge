package com.skillforge.backend.controller;

import com.skillforge.backend.entity.Subject;
import com.skillforge.backend.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin(origins = "*")
public class SubjectController {
    @Autowired
    private SubjectRepository subjectRepository;

    @GetMapping
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Subject getSubject(@PathVariable Long id) {
        return subjectRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Subject createSubject(@RequestBody Subject subject) {
        return subjectRepository.save(subject);
    }
    
    @PutMapping("/{id}")
    public Subject updateSubject(@PathVariable Long id, @RequestBody Subject details) {
        Subject subject = subjectRepository.findById(id).orElse(null);
        if(subject != null) {
            subject.setName(details.getName());
            subject.setDescription(details.getDescription());
            return subjectRepository.save(subject);
        }
        return null;
    }
    
    @DeleteMapping("/{id}")
    public void deleteSubject(@PathVariable Long id) {
        subjectRepository.deleteById(id);
    }
}
