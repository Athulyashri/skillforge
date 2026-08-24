package com.skillforge.backend.service;

import com.skillforge.backend.dto.SkillAnalysisDTO;
import com.skillforge.backend.entity.QuizAnswer;
import com.skillforge.backend.entity.QuizAttempt;
import com.skillforge.backend.repository.QuizAnswerRepository;
import com.skillforge.backend.repository.QuizAttemptRepository;
import com.skillforge.backend.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SkillAnalysisService {
    @Autowired private QuizAttemptRepository attemptRepo;
    @Autowired private QuizAnswerRepository answerRepo;
    @Autowired private SubjectRepository subjectRepo;

    public SkillAnalysisDTO analyzeSkill(Long userId, Long subjectId) {
        List<QuizAttempt> attempts = attemptRepo.findByUserIdAndSubjectId(userId, subjectId);
        if (attempts.isEmpty()) {
            return null; // Handle in controller
        }

        double totalScoreSum = 0;
        int totalAttempts = attempts.size();
        
        List<QuizAnswer> allAnswers = new ArrayList<>();
        for (QuizAttempt a : attempts) {
            totalScoreSum += a.getScore();
            allAnswers.addAll(answerRepo.findByQuizAttemptId(a.getId()));
        }

        double overallScore = totalScoreSum / totalAttempts;
        String skillLevel = calculateLevel(overallScore);

        // Difficulty performance
        Map<String, Double> difficultyPerf = new HashMap<>();
        difficultyPerf.put("easy", calcAccuracy(allAnswers, "EASY"));
        difficultyPerf.put("intermediate", calcAccuracy(allAnswers, "INTERMEDIATE"));
        difficultyPerf.put("difficult", calcAccuracy(allAnswers, "DIFFICULT"));

        // Topic performance
        Map<String, List<QuizAnswer>> answersByTopic = allAnswers.stream()
                .collect(Collectors.groupingBy(a -> a.getTopic().getName()));

        List<SkillAnalysisDTO.TopicScoreDTO> strong = new ArrayList<>();
        List<SkillAnalysisDTO.TopicScoreDTO> avg = new ArrayList<>();
        List<SkillAnalysisDTO.TopicScoreDTO> weak = new ArrayList<>();

        for (Map.Entry<String, List<QuizAnswer>> entry : answersByTopic.entrySet()) {
            double topicAcc = calcAccuracyList(entry.getValue());
            SkillAnalysisDTO.TopicScoreDTO td = new SkillAnalysisDTO.TopicScoreDTO(entry.getKey(), topicAcc);
            if (topicAcc <= 40) weak.add(td);
            else if (topicAcc <= 70) avg.add(td);
            else strong.add(td);
        }
        
        strong.sort((a,b) -> Double.compare(b.getScore(), a.getScore()));
        avg.sort((a,b) -> Double.compare(b.getScore(), a.getScore()));
        weak.sort((a,b) -> Double.compare(a.getScore(), b.getScore()));

        SkillAnalysisDTO dto = new SkillAnalysisDTO();
        dto.setSubject(subjectRepo.findById(subjectId).get().getName());
        dto.setOverallScore(Math.round(overallScore * 100.0)/100.0);
        dto.setSkillLevel(skillLevel);
        dto.setDifficultyPerformance(difficultyPerf);
        dto.setStrongTopics(strong);
        dto.setAverageTopics(avg);
        dto.setWeakTopics(weak);

        return dto;
    }

    private String calculateLevel(double score) {
        if (score <= 40) return "BEGINNER";
        if (score <= 70) return "INTERMEDIATE";
        return "ADVANCED";
    }

    private double calcAccuracy(List<QuizAnswer> answers, String diff) {
        List<QuizAnswer> filtered = answers.stream()
                .filter(a -> a.getQuestion().getDifficulty().name().equalsIgnoreCase(diff))
                .collect(Collectors.toList());
        return calcAccuracyList(filtered);
    }

    private double calcAccuracyList(List<QuizAnswer> filtered) {
        if (filtered.isEmpty()) return 0.0;
        long correct = filtered.stream().filter(QuizAnswer::isCorrect).count();
        double acc = ((double) correct / filtered.size()) * 100;
        return Math.round(acc * 100.0) / 100.0;
    }
}
