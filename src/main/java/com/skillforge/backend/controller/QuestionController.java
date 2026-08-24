package com.skillforge.backend.controller;

import com.skillforge.backend.entity.Question;
import com.skillforge.backend.entity.Subject;
import com.skillforge.backend.entity.Topic;
import com.skillforge.backend.entity.Difficulty;
import com.skillforge.backend.service.QuestionService;
import com.skillforge.backend.repository.SubjectRepository;
import com.skillforge.backend.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {
    @Autowired private QuestionService questionService;
    @Autowired private SubjectRepository subjectRepository;
    @Autowired private TopicRepository topicRepository;

    @GetMapping
    public List<Question> getAllQuestions() { return questionService.getAllQuestions(); }

    @GetMapping("/{id}")
    public Question getQuestion(@PathVariable Long id) { return questionService.getQuestionById(id); }

    @GetMapping("/subject/{subjectId}")
    public List<Question> getBySubject(@PathVariable Long subjectId) { return questionService.getQuestionsBySubject(subjectId); }

    @GetMapping("/topic/{topicId}")
    public List<Question> getByTopic(@PathVariable Long topicId) { return questionService.getQuestionsByTopic(topicId); }

    @GetMapping("/difficulty/{difficulty}")
    public List<Question> getByDifficulty(@PathVariable String difficulty) {
        return questionService.getQuestionsByDifficulty(Difficulty.valueOf(difficulty.toUpperCase()));
    }

    @GetMapping("/subject/{subjectId}/difficulty/{difficulty}")
    public List<Question> getBySubjectAndDifficulty(@PathVariable Long subjectId, @PathVariable String difficulty) {
        return questionService.getQuestionsBySubjectAndDifficulty(subjectId, Difficulty.valueOf(difficulty.toUpperCase()));
    }

    @PostMapping
    public ResponseEntity<?> createQuestion(@RequestBody Map<String, Object> payload) {
        return saveOrUpdateQuestion(new Question(), payload);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateQuestion(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        Question q = questionService.getQuestionById(id);
        if (q == null) return ResponseEntity.notFound().build();
        return saveOrUpdateQuestion(q, payload);
    }

    private ResponseEntity<?> saveOrUpdateQuestion(Question q, Map<String, Object> p) {
        try {
            q.setQuestionText((String) p.get("questionText"));
            q.setOptionA((String) p.get("optionA"));
            q.setOptionB((String) p.get("optionB"));
            q.setOptionC((String) p.get("optionC"));
            q.setOptionD((String) p.get("optionD"));
            q.setCorrectAnswer((String) p.get("correctAnswer"));
            q.setExplanation((String) p.get("explanation"));
            q.setDifficulty(Difficulty.valueOf(((String) p.get("difficulty")).toUpperCase()));
            
            Number subjectId = (Number) p.get("subjectId");
            Number topicId = (Number) p.get("topicId");
            
            Subject s = subjectRepository.findById(subjectId.longValue()).orElseThrow();
            Topic t = topicRepository.findById(topicId.longValue()).orElseThrow();
            
            q.setSubject(s);
            q.setTopic(t);
            return ResponseEntity.ok(questionService.saveQuestion(q));
        } catch(Exception e) {
            return ResponseEntity.badRequest().body("Error saving question: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.ok().build();
    }
}
