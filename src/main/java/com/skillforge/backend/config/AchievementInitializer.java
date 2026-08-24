package com.skillforge.backend.config;

import com.skillforge.backend.entity.Achievement;
import com.skillforge.backend.repository.AchievementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AchievementInitializer implements CommandLineRunner {
    @Autowired private AchievementRepository achievementRepo;

    @Override
    public void run(String... args) throws Exception {
        if(achievementRepo.count() == 0) {
            achievementRepo.save(new Achievement("FIRST_QUIZ", "First Quiz", "Complete your first quiz", "??", "Complete 1 quiz"));
            achievementRepo.save(new Achievement("QUIZ_MASTER", "Quiz Master", "Complete 5 quizzes", "??", "Complete 5 quizzes"));
            achievementRepo.save(new Achievement("PERFECT_SCORE", "Perfect Score", "Score 100% in a quiz", "??", "Score 100%"));
            achievementRepo.save(new Achievement("SKILL_IMPROVER", "Skill Improver", "Improve your score by at least 20 percentage points", "??", "Improve by 20%"));
            achievementRepo.save(new Achievement("JAVA_EXPLORER", "Java Explorer", "Attempt quizzes covering multiple Java topics", "?", "5 Java topics"));
            achievementRepo.save(new Achievement("TOPIC_SPECIALIST", "Topic Specialist", "Achieve 80% or more in a topic", "?", "80% in topic"));
            achievementRepo.save(new Achievement("DIFFICULTY_CHALLENGER", "Difficulty Challenger", "Complete Easy, Intermediate and Difficult quizzes", "??", "All difficulties"));
        }
    }
}
