package com.skillforge.backend.dto;
import java.util.List;
public class DifficultyProgressDTO {
    private List<Double> easy;
    private List<Double> intermediate;
    private List<Double> difficult;
    public List<Double> getEasy() { return easy; } public void setEasy(List<Double> e) { this.easy = e; }
    public List<Double> getIntermediate() { return intermediate; } public void setIntermediate(List<Double> i) { this.intermediate = i; }
    public List<Double> getDifficult() { return difficult; } public void setDifficult(List<Double> d) { this.difficult = d; }
}
