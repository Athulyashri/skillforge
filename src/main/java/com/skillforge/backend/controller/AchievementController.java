package com.skillforge.backend.controller;

import com.skillforge.backend.dto.AchievementDTO;
import com.skillforge.backend.service.AchievementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/achievements")
@CrossOrigin(origins = "*")
public class AchievementController {
    @Autowired private AchievementService achievementService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getEarned(@PathVariable Long userId) {
        Map<String, Object> map = new HashMap<>();
        map.put("achievements", achievementService.getUserAchievements(userId));
        return ResponseEntity.ok(map);
    }

    @GetMapping("/user/{userId}/available")
    public ResponseEntity<?> getAvailable(@PathVariable Long userId) {
        Map<String, Object> map = new HashMap<>();
        map.put("achievements", achievementService.getAvailableAchievements(userId));
        return ResponseEntity.ok(map);
    }
}
