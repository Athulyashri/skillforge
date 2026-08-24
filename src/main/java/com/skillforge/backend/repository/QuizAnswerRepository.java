package com.skillforge.backend.repository;
import com.skillforge.backend.entity.QuizAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuizAnswerRepository extends JpaRepository<QuizAnswer, Long> {
    List<QuizAnswer> findByQuizAttemptId(Long quizAttemptId);
}
