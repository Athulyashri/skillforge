package com.skillforge.backend.dto;
public class AttemptProgressDTO {
    private Long attemptId;
    private double score;
    private double accuracy;
    private String completedAt;
    // Getters and setters
    public Long getAttemptId() { return attemptId; } public void setAttemptId(Long a) { this.attemptId = a; }
    public double getScore() { return score; } public void setScore(double s) { this.score = s; }
    public double getAccuracy() { return accuracy; } public void setAccuracy(double a) { this.accuracy = a; }
    public String getCompletedAt() { return completedAt; } public void setCompletedAt(String c) { this.completedAt = c; }
}
