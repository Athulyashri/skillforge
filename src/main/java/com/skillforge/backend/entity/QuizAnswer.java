package com.skillforge.backend.entity;
import jakarta.persistence.*;

@Entity
public class QuizAnswer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    
    @ManyToOne @JoinColumn(name = "quiz_attempt_id", nullable = false) private QuizAttempt quizAttempt;
    @ManyToOne @JoinColumn(name = "question_id", nullable = false) private Question question;
    @ManyToOne @JoinColumn(name = "topic_id", nullable = false) private Topic topic;
    
    private String selectedAnswer;
    private boolean correct;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public QuizAttempt getQuizAttempt() { return quizAttempt; }
    public void setQuizAttempt(QuizAttempt quizAttempt) { this.quizAttempt = quizAttempt; }
    public Question getQuestion() { return question; }
    public void setQuestion(Question question) { this.question = question; }
    public Topic getTopic() { return topic; }
    public void setTopic(Topic topic) { this.topic = topic; }
    public String getSelectedAnswer() { return selectedAnswer; }
    public void setSelectedAnswer(String selectedAnswer) { this.selectedAnswer = selectedAnswer; }
    public boolean isCorrect() { return correct; }
    public void setCorrect(boolean correct) { this.correct = correct; }
}
