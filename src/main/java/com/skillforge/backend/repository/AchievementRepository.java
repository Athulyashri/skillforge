package com.skillforge.backend.repository;
import com.skillforge.backend.entity.Achievement;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AchievementRepository extends JpaRepository<Achievement, Long> {
    Achievement findByCode(String code);
}
