package com.skillforge.backend.service;

import com.skillforge.backend.entity.Question;
import com.skillforge.backend.entity.Difficulty;
import com.skillforge.backend.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository questionRepository;

    public Question saveQuestion(Question question) {
        return questionRepository.save(question);
    }
    public List<Question> getAllQuestions() { return questionRepository.findAll(); }
    public Question getQuestionById(Long id) { return questionRepository.findById(id).orElse(null); }
    public void deleteQuestion(Long id) { questionRepository.deleteById(id); }
    public List<Question> getQuestionsBySubject(Long subjectId) { return questionRepository.findBySubjectId(subjectId); }
    public List<Question> getQuestionsByTopic(Long topicId) { return questionRepository.findByTopicId(topicId); }
    public List<Question> getQuestionsByDifficulty(Difficulty difficulty) { return questionRepository.findByDifficulty(difficulty); }
    public List<Question> getQuestionsBySubjectAndDifficulty(Long subjectId, Difficulty difficulty) {
        return questionRepository.findBySubjectIdAndDifficulty(subjectId, difficulty);
    }
}
