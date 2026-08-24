package com.skillforge.backend.controller;

import com.skillforge.backend.dto.RecommendationResponseDTO;
import com.skillforge.backend.dto.SkillAnalysisDTO;
import com.skillforge.backend.service.RecommendationService;
import com.skillforge.backend.service.SkillAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AnalyticsController {
    @Autowired private SkillAnalysisService skillService;
    @Autowired private RecommendationService recService;

    @GetMapping("/analytics/user/{userId}/subject/{subjectId}")
    public ResponseEntity<?> getAnalytics(@PathVariable Long userId, @PathVariable Long subjectId) {
        SkillAnalysisDTO dto = skillService.analyzeSkill(userId, subjectId);
        if (dto == null) {
            Map<String, String> map = new HashMap<>();
            map.put("message", "No quiz attempts found for this subject.");
            return ResponseEntity.ok(map);
        }
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/recommendations/user/{userId}/subject/{subjectId}")
    public ResponseEntity<?> getRecommendations(@PathVariable Long userId, @PathVariable Long subjectId) {
        RecommendationResponseDTO dto = recService.getRecommendations(userId, subjectId);
        if (dto == null) {
            Map<String, String> map = new HashMap<>();
            map.put("message", "No quiz attempts found for this subject.");
            return ResponseEntity.ok(map);
        }
        return ResponseEntity.ok(dto);
    }
}
