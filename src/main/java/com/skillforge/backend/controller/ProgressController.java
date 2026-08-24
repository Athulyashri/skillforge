package com.skillforge.backend.controller;

import com.skillforge.backend.dto.ProgressDTO;
import com.skillforge.backend.service.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/progress")
@CrossOrigin(origins = "*")
public class ProgressController {

    @Autowired private ProgressService progressService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAllProgress(@PathVariable Long userId) {
        List<ProgressDTO> list = progressService.getAllProgress(userId);
        if (list == null || list.isEmpty()) {
            Map<String, String> m = new HashMap<>();
            m.put("message", "No quiz attempts found.");
            return ResponseEntity.ok(m);
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/user/{userId}/subject/{subjectId}")
    public ResponseEntity<?> getProgress(@PathVariable Long userId, @PathVariable Long subjectId) {
        ProgressDTO dto = progressService.getProgress(userId, subjectId);
        if (dto == null) {
            Map<String, String> m = new HashMap<>();
            m.put("message", "No quiz attempts found.");
            return ResponseEntity.ok(m);
        }
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/user/{userId}/subject/{subjectId}/topics")
    public ResponseEntity<?> getTopicProgress(@PathVariable Long userId, @PathVariable Long subjectId) {
        ProgressDTO dto = progressService.getProgress(userId, subjectId);
        if (dto == null) {
            Map<String, String> m = new HashMap<>();
            m.put("message", "No quiz attempts found.");
            return ResponseEntity.ok(m);
        }
        Map<String, Object> response = new HashMap<>();
        response.put("topics", dto.getTopicProgress());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}/subject/{subjectId}/difficulty")
    public ResponseEntity<?> getDifficultyProgress(@PathVariable Long userId, @PathVariable Long subjectId) {
        ProgressDTO dto = progressService.getProgress(userId, subjectId);
        if (dto == null) {
            Map<String, String> m = new HashMap<>();
            m.put("message", "No quiz attempts found.");
            return ResponseEntity.ok(m);
        }
        return ResponseEntity.ok(dto.getDifficultyProgress());
    }
}
