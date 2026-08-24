package com.skillforge.backend.service;

import com.skillforge.backend.dto.*;
import com.skillforge.backend.entity.*;
import com.skillforge.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProgressService {
    @Autowired private QuizAttemptRepository attemptRepo;
    @Autowired private QuizAnswerRepository answerRepo;
    @Autowired private SubjectRepository subjectRepo;
    @Autowired private ProgressInsightService insightService;

    public ProgressDTO getProgress(Long userId, Long subjectId) {
        List<QuizAttempt> attempts = attemptRepo.findByUserIdAndSubjectId(userId, subjectId);
        if (attempts.isEmpty()) return null;

        // Sort chronological
        attempts.sort(Comparator.comparing(QuizAttempt::getCompletedAt));

        ProgressDTO dto = new ProgressDTO();
        dto.setSubject(subjectRepo.findById(subjectId).get().getName());
        
        List<AttemptProgressDTO> attDTOs = new ArrayList<>();
        double sum = 0, highest = -1;
        
        for (QuizAttempt a : attempts) {
            AttemptProgressDTO ad = new AttemptProgressDTO();
            ad.setAttemptId(a.getId());
            ad.setScore(a.getScore());
            ad.setAccuracy(a.getAccuracy());
            ad.setCompletedAt(a.getCompletedAt().toString());
            attDTOs.add(ad);
            
            sum += a.getScore();
            if (a.getScore() > highest) highest = a.getScore();
        }

        double first = attDTOs.get(0).getScore();
        double latest = attDTOs.get(attDTOs.size() - 1).getScore();
        double avg = sum / attDTOs.size();
        
        dto.setAttempts(attDTOs);
        dto.setFirstScore(Math.round(first * 100.0) / 100.0);
        dto.setLatestScore(Math.round(latest * 100.0) / 100.0);
        dto.setHighestScore(Math.round(highest * 100.0) / 100.0);
        dto.setAverageScore(Math.round(avg * 100.0) / 100.0);
        dto.setImprovement(Math.round((latest - first) * 100.0) / 100.0);

        // Group answers by attempt, then by topic/difficulty
        Map<String, List<Double>> topicHist = new HashMap<>();
        List<Double> easyHist = new ArrayList<>();
        List<Double> intHist = new ArrayList<>();
        List<Double> diffHist = new ArrayList<>();

        for (QuizAttempt a : attempts) {
            List<QuizAnswer> answers = answerRepo.findByQuizAttemptId(a.getId());
            
            // Topic accuracy for this attempt
            Map<String, List<QuizAnswer>> byTopic = answers.stream().collect(Collectors.groupingBy(ans -> ans.getTopic().getName()));
            for (Map.Entry<String, List<QuizAnswer>> entry : byTopic.entrySet()) {
                double acc = calcAcc(entry.getValue());
                topicHist.computeIfAbsent(entry.getKey(), k -> new ArrayList<>()).add(acc);
            }

            // Difficulty accuracy for this attempt
            Map<String, List<QuizAnswer>> byDiff = answers.stream().collect(Collectors.groupingBy(ans -> ans.getQuestion().getDifficulty().name()));
            easyHist.add(calcAcc(byDiff.getOrDefault("EASY", Collections.emptyList())));
            intHist.add(calcAcc(byDiff.getOrDefault("INTERMEDIATE", Collections.emptyList())));
            diffHist.add(calcAcc(byDiff.getOrDefault("DIFFICULT", Collections.emptyList())));
        }

        List<TopicProgressDTO> tpList = new ArrayList<>();
        List<String> improvingTopics = new ArrayList<>();
        for (Map.Entry<String, List<Double>> e : topicHist.entrySet()) {
            tpList.add(new TopicProgressDTO(e.getKey(), e.getValue()));
            if (e.getValue().size() >= 2) {
                double firstTopic = e.getValue().get(0);
                double latestTopic = e.getValue().get(e.getValue().size()-1);
                if (latestTopic > firstTopic && latestTopic > 50) improvingTopics.add(e.getKey());
            }
        }
        dto.setTopicProgress(tpList);

        DifficultyProgressDTO dp = new DifficultyProgressDTO();
        dp.setEasy(easyHist); dp.setIntermediate(intHist); dp.setDifficult(diffHist);
        dto.setDifficultyProgress(dp);

        double easyAvg = easyHist.stream().mapToDouble(d -> d).average().orElse(0);
        double diffAvg = diffHist.stream().mapToDouble(d -> d).average().orElse(0);
        
        dto.setInsights(insightService.generateInsights(first, latest, easyAvg, diffAvg, improvingTopics));

        return dto;
    }

    public List<ProgressDTO> getAllProgress(Long userId) {
        List<QuizAttempt> allAttempts = attemptRepo.findByUserIdOrderByCompletedAtDesc(userId);
        Set<Long> subjectIds = allAttempts.stream()
                .map(a -> a.getSubject().getId())
                .collect(Collectors.toSet());
        
        List<ProgressDTO> results = new ArrayList<>();
        for(Long sId : subjectIds) {
            ProgressDTO p = getProgress(userId, sId);
            if(p != null) results.add(p);
        }
        return results;
    }

    private double calcAcc(List<QuizAnswer> list) {
        if (list == null || list.isEmpty()) return 0.0;
        long c = list.stream().filter(QuizAnswer::isCorrect).count();
        return Math.round(((double) c / list.size()) * 10000.0) / 100.0;
    }
}
