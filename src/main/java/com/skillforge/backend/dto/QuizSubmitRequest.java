package com.skillforge.backend.dto;
import java.util.List;

public class QuizSubmitRequest {
    private Long userId;
    private Long subjectId;
    private String difficulty;
    private List<AnswerSubmitDTO> answers;

    public Long getUserId() { return userId; } public void setUserId(Long u) { this.userId = u; }
    public Long getSubjectId() { return subjectId; } public void setSubjectId(Long s) { this.subjectId = s; }
    public String getDifficulty() { return difficulty; } public void setDifficulty(String d) { this.difficulty = d; }
    public List<AnswerSubmitDTO> getAnswers() { return answers; } public void setAnswers(List<AnswerSubmitDTO> a) { this.answers = a; }

    public static class AnswerSubmitDTO {
        private Long questionId;
        private String selectedAnswer;
        public Long getQuestionId() { return questionId; } public void setQuestionId(Long q) { this.questionId = q; }
        public String getSelectedAnswer() { return selectedAnswer; } public void setSelectedAnswer(String s) { this.selectedAnswer = s; }
    }
}
