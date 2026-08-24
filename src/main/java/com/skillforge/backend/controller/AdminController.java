package com.skillforge.backend.controller;

import com.skillforge.backend.dto.AdminStatsDTO;
import com.skillforge.backend.repository.QuestionRepository;
import com.skillforge.backend.repository.SubjectRepository;
import com.skillforge.backend.repository.TopicRepository;
import com.skillforge.backend.repository.UserRepository;
import com.skillforge.backend.entity.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {
    @Autowired private UserRepository userRepo;
    @Autowired private SubjectRepository subjectRepo;
    @Autowired private TopicRepository topicRepo;
    @Autowired private QuestionRepository questionRepo;

    @GetMapping("/stats")
    public ResponseEntity<AdminStatsDTO> getStats() {
        AdminStatsDTO dto = new AdminStatsDTO();
        dto.setTotalUsers(userRepo.count());
        dto.setTotalSubjects(subjectRepo.count());
        dto.setTotalTopics(topicRepo.count());
        
        List<Question> questions = questionRepo.findAll();
        dto.setTotalQuestions(questions.size());
        
        Map<String, Long> dist = questions.stream()
            .collect(Collectors.groupingBy(q -> q.getDifficulty().name(), Collectors.counting()));
            
        dto.setDifficultyDistribution(dist);
        return ResponseEntity.ok(dto);
    }
}
