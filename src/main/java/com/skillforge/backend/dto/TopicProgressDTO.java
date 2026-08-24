package com.skillforge.backend.dto;
import java.util.List;
public class TopicProgressDTO {
    private String topic;
    private List<Double> scores;
    public TopicProgressDTO(String topic, List<Double> scores) { this.topic = topic; this.scores = scores; }
    public String getTopic() { return topic; } public void setTopic(String t) { this.topic = t; }
    public List<Double> getScores() { return scores; } public void setScores(List<Double> s) { this.scores = s; }
}
