package com.skillforge.backend.repository;
import com.skillforge.backend.entity.Question;
import com.skillforge.backend.entity.Difficulty;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findBySubjectId(Long subjectId);
    List<Question> findByTopicId(Long topicId);
    List<Question> findByDifficulty(Difficulty difficulty);
    List<Question> findBySubjectIdAndDifficulty(Long subjectId, Difficulty difficulty);
    List<Question> findByTopicIdAndDifficulty(Long topicId, Difficulty difficulty);
}
