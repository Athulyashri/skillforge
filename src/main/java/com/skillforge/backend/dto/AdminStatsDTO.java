package com.skillforge.backend.dto;
import java.util.Map;
public class AdminStatsDTO {
    private long totalUsers;
    private long totalSubjects;
    private long totalTopics;
    private long totalQuestions;
    private Map<String, Long> difficultyDistribution;

    public long getTotalUsers() { return totalUsers; } public void setTotalUsers(long t) { this.totalUsers = t; }
    public long getTotalSubjects() { return totalSubjects; } public void setTotalSubjects(long t) { this.totalSubjects = t; }
    public long getTotalTopics() { return totalTopics; } public void setTotalTopics(long t) { this.totalTopics = t; }
    public long getTotalQuestions() { return totalQuestions; } public void setTotalQuestions(long t) { this.totalQuestions = t; }
    public Map<String, Long> getDifficultyDistribution() { return difficultyDistribution; } public void setDifficultyDistribution(Map<String, Long> d) { this.difficultyDistribution = d; }
}
