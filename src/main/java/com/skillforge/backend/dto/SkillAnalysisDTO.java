package com.skillforge.backend.dto;
import java.util.List;
import java.util.Map;

public class SkillAnalysisDTO {
    private String subject;
    private double overallScore;
    private String skillLevel;
    private Map<String, Double> difficultyPerformance;
    private List<TopicScoreDTO> strongTopics;
    private List<TopicScoreDTO> averageTopics;
    private List<TopicScoreDTO> weakTopics;

    // Getters and Setters
    public String getSubject() { return subject; } public void setSubject(String s) { this.subject = s; }
    public double getOverallScore() { return overallScore; } public void setOverallScore(double o) { this.overallScore = o; }
    public String getSkillLevel() { return skillLevel; } public void setSkillLevel(String sl) { this.skillLevel = sl; }
    public Map<String, Double> getDifficultyPerformance() { return difficultyPerformance; } public void setDifficultyPerformance(Map<String, Double> d) { this.difficultyPerformance = d; }
    public List<TopicScoreDTO> getStrongTopics() { return strongTopics; } public void setStrongTopics(List<TopicScoreDTO> st) { this.strongTopics = st; }
    public List<TopicScoreDTO> getAverageTopics() { return averageTopics; } public void setAverageTopics(List<TopicScoreDTO> at) { this.averageTopics = at; }
    public List<TopicScoreDTO> getWeakTopics() { return weakTopics; } public void setWeakTopics(List<TopicScoreDTO> wt) { this.weakTopics = wt; }

    public static class TopicScoreDTO {
        private String topic;
        private double score;
        public TopicScoreDTO(String topic, double score) { this.topic = topic; this.score = score; }
        public String getTopic() { return topic; } public void setTopic(String t) { this.topic = t; }
        public double getScore() { return score; } public void setScore(double s) { this.score = s; }
    }
}
