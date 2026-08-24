package com.skillforge.backend.controller;

import com.skillforge.backend.dto.QuestionDTO;
import com.skillforge.backend.dto.QuizSubmitRequest;
import com.skillforge.backend.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quiz")
@CrossOrigin(origins = "*")
public class QuizController {

    @Autowired private QuizService quizService;

    @GetMapping("/start")
    public ResponseEntity<List<QuestionDTO>> startQuiz(
            @RequestParam Long userId,
            @RequestParam Long subjectId,
            @RequestParam String difficulty,
            @RequestParam int numberOfQuestions) {
        return ResponseEntity.ok(quizService.generateQuiz(userId, subjectId, difficulty, numberOfQuestions));
    }

    @PostMapping("/submit")
    public ResponseEntity<?> submitQuiz(@RequestBody QuizSubmitRequest request) {
        return ResponseEntity.ok(quizService.submitQuiz(request));
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getHistory(@PathVariable Long userId) {
        return ResponseEntity.ok(quizService.getHistory(userId));
    }

    @GetMapping("/stats/{userId}")
    public ResponseEntity<Map<String, Object>> getStats(@PathVariable Long userId) {
        return ResponseEntity.ok(quizService.getStats(userId));
    }
}
