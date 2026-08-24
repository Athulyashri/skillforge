package com.skillforge.backend.dto;
import java.util.List;

public class RecommendationResponseDTO {
    private String subject;
    private List<RecommendationDTO> recommendations;

    public String getSubject() { return subject; } public void setSubject(String s) { this.subject = s; }
    public List<RecommendationDTO> getRecommendations() { return recommendations; } public void setRecommendations(List<RecommendationDTO> r) { this.recommendations = r; }

    public static class RecommendationDTO {
        private String topic;
        private String priority;
        private double score;
        private List<String> topicsToStudy;

        public RecommendationDTO(String topic, String priority, double score, List<String> topicsToStudy) {
            this.topic = topic; this.priority = priority; this.score = score; this.topicsToStudy = topicsToStudy;
        }
        public String getTopic() { return topic; } public void setTopic(String t) { this.topic = t; }
        public String getPriority() { return priority; } public void setPriority(String p) { this.priority = p; }
        public double getScore() { return score; } public void setScore(double s) { this.score = s; }
        public List<String> getTopicsToStudy() { return topicsToStudy; } public void setTopicsToStudy(List<String> t) { this.topicsToStudy = t; }
    }
}
