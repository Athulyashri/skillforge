package com.skillforge.backend.dto;
import java.util.List;
import java.util.Map;

public class ProgressDTO {
    private String subject;
    private double firstScore;
    private double latestScore;
    private double highestScore;
    private double averageScore;
    private double improvement;
    
    private List<AttemptProgressDTO> attempts;
    private List<TopicProgressDTO> topicProgress;
    private DifficultyProgressDTO difficultyProgress;
    private List<String> insights;

    // Getters and Setters
    public String getSubject() { return subject; } public void setSubject(String s) { this.subject = s; }
    public double getFirstScore() { return firstScore; } public void setFirstScore(double d) { this.firstScore = d; }
    public double getLatestScore() { return latestScore; } public void setLatestScore(double d) { this.latestScore = d; }
    public double getHighestScore() { return highestScore; } public void setHighestScore(double d) { this.highestScore = d; }
    public double getAverageScore() { return averageScore; } public void setAverageScore(double d) { this.averageScore = d; }
    public double getImprovement() { return improvement; } public void setImprovement(double d) { this.improvement = d; }
    public List<AttemptProgressDTO> getAttempts() { return attempts; } public void setAttempts(List<AttemptProgressDTO> a) { this.attempts = a; }
    public List<TopicProgressDTO> getTopicProgress() { return topicProgress; } public void setTopicProgress(List<TopicProgressDTO> t) { this.topicProgress = t; }
    public DifficultyProgressDTO getDifficultyProgress() { return difficultyProgress; } public void setDifficultyProgress(DifficultyProgressDTO d) { this.difficultyProgress = d; }
    public List<String> getInsights() { return insights; } public void setInsights(List<String> i) { this.insights = i; }
}
