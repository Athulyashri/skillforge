package com.skillforge.backend.dto;
public class QuestionDTO {
    private Long questionId;
    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private Long topicId;
    private String topicName;
    private String difficulty;
    // Getters and Setters
    public Long getQuestionId() { return questionId; } public void setQuestionId(Long id) { this.questionId = id; }
    public String getQuestionText() { return questionText; } public void setQuestionText(String t) { this.questionText = t; }
    public String getOptionA() { return optionA; } public void setOptionA(String a) { this.optionA = a; }
    public String getOptionB() { return optionB; } public void setOptionB(String b) { this.optionB = b; }
    public String getOptionC() { return optionC; } public void setOptionC(String c) { this.optionC = c; }
    public String getOptionD() { return optionD; } public void setOptionD(String d) { this.optionD = d; }
    public Long getTopicId() { return topicId; } public void setTopicId(Long id) { this.topicId = id; }
    public String getTopicName() { return topicName; } public void setTopicName(String n) { this.topicName = n; }
    public String getDifficulty() { return difficulty; } public void setDifficulty(String d) { this.difficulty = d; }
}
