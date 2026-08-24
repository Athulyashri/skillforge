package com.skillforge.backend.service;

import com.skillforge.backend.dto.AchievementDTO;
import com.skillforge.backend.entity.*;
import com.skillforge.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AchievementService {
    @Autowired private AchievementRepository achRepo;
    @Autowired private UserAchievementRepository userAchRepo;
    @Autowired private QuizAttemptRepository attemptRepo;
    @Autowired private QuizAnswerRepository answerRepo;

    public List<AchievementDTO> evaluateAchievements(User user, QuizAttempt currentAttempt) {
        List<AchievementDTO> newlyUnlocked = new ArrayList<>();
        List<QuizAttempt> allAttempts = attemptRepo.findByUserIdOrderByCompletedAtDesc(user.getId());

        // Check FIRST_QUIZ
        if(allAttempts.size() >= 1) checkAndAward(user, "FIRST_QUIZ", newlyUnlocked);

        // Check QUIZ_MASTER
        if(allAttempts.size() >= 5) checkAndAward(user, "QUIZ_MASTER", newlyUnlocked);

        // Check PERFECT_SCORE
        if(currentAttempt.getScore() == 100.0) checkAndAward(user, "PERFECT_SCORE", newlyUnlocked);

        // Check SKILL_IMPROVER (+20% from any older attempt in same subject)
        List<QuizAttempt> subjAttempts = allAttempts.stream()
                .filter(a -> a.getSubject().getId().equals(currentAttempt.getSubject().getId()))
                .collect(Collectors.toList());
        
        for(QuizAttempt old : subjAttempts) {
            if(old.getId().equals(currentAttempt.getId())) continue;
            if(currentAttempt.getScore() - old.getScore() >= 20.0) {
                checkAndAward(user, "SKILL_IMPROVER", newlyUnlocked);
                break;
            }
        }

        // Check JAVA_EXPLORER (5 topics in Java)
        if(currentAttempt.getSubject().getName().equalsIgnoreCase("Java")) {
            Set<String> topicsAttempted = new HashSet<>();
            for(QuizAttempt a : subjAttempts) {
                List<QuizAnswer> ans = answerRepo.findByQuizAttemptId(a.getId());
                ans.forEach(an -> topicsAttempted.add(an.getTopic().getName()));
            }
            if(topicsAttempted.size() >= 5) checkAndAward(user, "JAVA_EXPLORER", newlyUnlocked);
        }

        // Check TOPIC_SPECIALIST (>= 80% in a topic in current attempt)
        List<QuizAnswer> currentAnswers = answerRepo.findByQuizAttemptId(currentAttempt.getId());
        Map<String, List<QuizAnswer>> byTopic = currentAnswers.stream().collect(Collectors.groupingBy(a -> a.getTopic().getName()));
        for(List<QuizAnswer> ansList : byTopic.values()) {
            long correct = ansList.stream().filter(QuizAnswer::isCorrect).count();
            if(((double) correct / ansList.size()) * 100 >= 80.0) {
                checkAndAward(user, "TOPIC_SPECIALIST", newlyUnlocked);
                break;
            }
        }

        // Check DIFFICULTY_CHALLENGER
        Set<String> diffs = allAttempts.stream().map(a -> a.getDifficulty().toUpperCase()).collect(Collectors.toSet());
        if(diffs.contains("EASY") && diffs.contains("INTERMEDIATE") && diffs.contains("DIFFICULT")) {
            checkAndAward(user, "DIFFICULTY_CHALLENGER", newlyUnlocked);
        }

        return newlyUnlocked;
    }

    private void checkAndAward(User user, String code, List<AchievementDTO> newlyUnlocked) {
        if(!userAchRepo.existsByUserIdAndAchievementCode(user.getId(), code)) {
            Achievement a = achRepo.findByCode(code);
            if(a != null) {
                UserAchievement ua = new UserAchievement();
                ua.setUser(user);
                ua.setAchievement(a);
                ua.setEarnedAt(LocalDateTime.now());
                userAchRepo.save(ua);
                
                AchievementDTO dto = new AchievementDTO();
                dto.setId(a.getId());
                dto.setCode(a.getCode());
                dto.setName(a.getName());
                dto.setDescription(a.getDescription());
                dto.setIcon(a.getIcon());
                dto.setEarnedAt(ua.getEarnedAt().toString());
                newlyUnlocked.add(dto);
            }
        }
    }

    public List<AchievementDTO> getUserAchievements(Long userId) {
        return userAchRepo.findByUserId(userId).stream().map(ua -> {
            AchievementDTO d = new AchievementDTO();
            d.setId(ua.getAchievement().getId());
            d.setCode(ua.getAchievement().getCode());
            d.setName(ua.getAchievement().getName());
            d.setDescription(ua.getAchievement().getDescription());
            d.setIcon(ua.getAchievement().getIcon());
            d.setEarnedAt(ua.getEarnedAt().toString());
            return d;
        }).collect(Collectors.toList());
    }

    public List<AchievementDTO> getAvailableAchievements(Long userId) {
        List<UserAchievement> earned = userAchRepo.findByUserId(userId);
        Set<Long> earnedIds = earned.stream().map(ua -> ua.getAchievement().getId()).collect(Collectors.toSet());
        
        return achRepo.findAll().stream().filter(a -> !earnedIds.contains(a.getId())).map(a -> {
            AchievementDTO d = new AchievementDTO();
            d.setId(a.getId());
            d.setCode(a.getCode());
            d.setName(a.getName());
            d.setDescription(a.getDescription());
            d.setIcon(a.getIcon());
            return d;
        }).collect(Collectors.toList());
    }
}
