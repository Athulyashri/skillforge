package com.skillforge.backend.service;

import com.skillforge.backend.dto.RecommendationResponseDTO;
import com.skillforge.backend.dto.SkillAnalysisDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RecommendationService {
    @Autowired private SkillAnalysisService skillAnalysisService;

    public RecommendationResponseDTO getRecommendations(Long userId, Long subjectId) {
        SkillAnalysisDTO analysis = skillAnalysisService.analyzeSkill(userId, subjectId);
        if (analysis == null) return null;

        List<RecommendationResponseDTO.RecommendationDTO> recs = new ArrayList<>();

        for (SkillAnalysisDTO.TopicScoreDTO weak : analysis.getWeakTopics()) {
            recs.add(new RecommendationResponseDTO.RecommendationDTO(
                    weak.getTopic(), "HIGH", weak.getScore(), getTopicsToStudy(weak.getTopic())
            ));
        }
        for (SkillAnalysisDTO.TopicScoreDTO avg : analysis.getAverageTopics()) {
            recs.add(new RecommendationResponseDTO.RecommendationDTO(
                    avg.getTopic(), "MEDIUM", avg.getScore(), getTopicsToStudy(avg.getTopic())
            ));
        }

        // Sort: HIGH first, then MEDIUM, then lower score first
        recs.sort((a, b) -> {
            if (!a.getPriority().equals(b.getPriority())) {
                return a.getPriority().equals("HIGH") ? -1 : 1;
            }
            return Double.compare(a.getScore(), b.getScore());
        });

        RecommendationResponseDTO res = new RecommendationResponseDTO();
        res.setSubject(analysis.getSubject());
        res.setRecommendations(recs);
        return res;
    }

    private List<String> getTopicsToStudy(String topic) {
        switch(topic) {
            case "Multithreading": return Arrays.asList("Thread lifecycle", "Creating threads", "Runnable", "Synchronization", "Inter-thread communication", "ExecutorService");
            case "Collections": return Arrays.asList("Java Collections Framework", "ArrayList vs LinkedList", "HashMap", "HashSet", "TreeMap", "Comparable and Comparator");
            case "Exception Handling": return Arrays.asList("try-catch-finally", "throw vs throws", "Checked vs unchecked exceptions", "Custom exceptions");
            case "OOP": return Arrays.asList("Classes & Objects", "Inheritance", "Polymorphism", "Encapsulation", "Abstraction");
            case "Java Basics": return Arrays.asList("Data types", "Variables", "Operators", "JVM, JRE, JDK");
            case "Inheritance": return Arrays.asList("extends keyword", "super keyword", "Method Overriding", "Types of inheritance");
            case "Strings": return Arrays.asList("String Pool", "Immutability", "StringBuilder vs StringBuffer", "Common String methods");
            default: return Arrays.asList("Review foundational concepts", "Practice coding exercises", "Read official documentation");
        }
    }
}
