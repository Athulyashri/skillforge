package com.skillforge.backend.service;

import com.skillforge.backend.dto.QuestionDTO;
import com.skillforge.backend.dto.QuizSubmitRequest;
import com.skillforge.backend.dto.AchievementDTO;
import com.skillforge.backend.entity.*;
import com.skillforge.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class QuizService {
    @Autowired private QuestionRepository questionRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private SubjectRepository subjectRepo;
    @Autowired private QuizAttemptRepository attemptRepo;
    @Autowired private QuizAnswerRepository answerRepo;
    @Autowired private AchievementService achievementService;

    public List<QuestionDTO> generateQuiz(Long userId, Long subjectId, String difficultyStr, int num) {
        userRepo.findById(userId).orElseThrow();
        subjectRepo.findById(subjectId).orElseThrow();
        List<Question> questions = new ArrayList<>();
        if ("MIXED".equalsIgnoreCase(difficultyStr)) {
            List<Question> all = questionRepo.findBySubjectId(subjectId);
            Collections.shuffle(all);
            questions = all.stream().limit(num).collect(Collectors.toList());
        } else {
            Difficulty diff = Difficulty.valueOf(difficultyStr.toUpperCase());
            List<Question> all = questionRepo.findBySubjectIdAndDifficulty(subjectId, diff);
            Collections.shuffle(all);
            questions = all.stream().limit(num).collect(Collectors.toList());
        }
        return questions.stream().map(q -> {
            QuestionDTO dto = new QuestionDTO();
            dto.setQuestionId(q.getId());
            dto.setQuestionText(q.getQuestionText());
            dto.setOptionA(q.getOptionA());
            dto.setOptionB(q.getOptionB());
            dto.setOptionC(q.getOptionC());
            dto.setOptionD(q.getOptionD());
            dto.setTopicId(q.getTopic().getId());
            dto.setTopicName(q.getTopic().getName());
            dto.setDifficulty(q.getDifficulty().name());
            return dto;
        }).collect(Collectors.toList());
    }

    public Map<String, Object> submitQuiz(QuizSubmitRequest req) {
        User user = userRepo.findById(req.getUserId()).orElseThrow();
        Subject subject = subjectRepo.findById(req.getSubjectId()).orElseThrow();
        int total = req.getAnswers().size();
        int correct = 0;
        List<QuizAnswer> answersToSave = new ArrayList<>();
        QuizAttempt attempt = new QuizAttempt();
        for (QuizSubmitRequest.AnswerSubmitDTO ansDto : req.getAnswers()) {
            Question q = questionRepo.findById(ansDto.getQuestionId()).orElseThrow();
            boolean isCorrect = false;
            if (q.getCorrectAnswer() != null && q.getCorrectAnswer().equalsIgnoreCase(ansDto.getSelectedAnswer())) {
                isCorrect = true; correct++;
            }
            QuizAnswer qa = new QuizAnswer();
            qa.setQuizAttempt(attempt);
            qa.setQuestion(q);
            qa.setTopic(q.getTopic());
            qa.setSelectedAnswer(ansDto.getSelectedAnswer());
            qa.setCorrect(isCorrect);
            answersToSave.add(qa);
        }
        int wrong = total - correct;
        double score = total > 0 ? ((double) correct / total) * 100 : 0;
        attempt.setUser(user);
        attempt.setSubject(subject);
        attempt.setDifficulty(req.getDifficulty());
        attempt.setTotalQuestions(total);
        attempt.setCorrectAnswers(correct);
        attempt.setWrongAnswers(wrong);
        attempt.setScore(score);
        attempt.setAccuracy(score);
        attempt.setStartedAt(LocalDateTime.now().minusMinutes(total));
        attempt.setCompletedAt(LocalDateTime.now());

        attempt = attemptRepo.save(attempt);
        answerRepo.saveAll(answersToSave);
        
        List<AchievementDTO> unlocked = achievementService.evaluateAchievements(user, attempt);

        Map<String, Object> result = new HashMap<>();
        result.put("attemptId", attempt.getId());
        result.put("totalQuestions", total);
        result.put("correctAnswers", correct);
        result.put("wrongAnswers", wrong);
        result.put("score", Math.round(score * 100.0) / 100.0);
        result.put("accuracy", Math.round(score * 100.0) / 100.0);
        result.put("subject", subject.getName());
        result.put("newAchievements", unlocked);
        return result;
    }

    public List<Map<String, Object>> getHistory(Long userId) {
        List<QuizAttempt> attempts = attemptRepo.findByUserIdOrderByCompletedAtDesc(userId);
        return attempts.stream().map(a -> {
            Map<String, Object> map = new HashMap<>();
            map.put("attemptId", a.getId());
            map.put("subject", a.getSubject().getName());
            map.put("difficulty", a.getDifficulty());
            map.put("totalQuestions", a.getTotalQuestions());
            map.put("correctAnswers", a.getCorrectAnswers());
            map.put("score", Math.round(a.getScore() * 100.0) / 100.0);
            map.put("accuracy", Math.round(a.getAccuracy() * 100.0) / 100.0);
            map.put("completedAt", a.getCompletedAt().toString());
            return map;
        }).collect(Collectors.toList());
    }

    public Map<String, Object> getStats(Long userId) {
        List<QuizAttempt> attempts = attemptRepo.findByUserIdOrderByCompletedAtDesc(userId);
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalQuizzes", attempts.size());
        stats.put("averageScore", attempts.isEmpty() ? 0 : attempts.stream().mapToDouble(QuizAttempt::getScore).average().orElse(0));
        stats.put("bestScore", attempts.isEmpty() ? 0 : attempts.stream().mapToDouble(QuizAttempt::getScore).max().orElse(0));
        return stats;
    }
}
