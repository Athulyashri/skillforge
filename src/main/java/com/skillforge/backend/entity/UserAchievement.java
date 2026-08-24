package com.skillforge.backend.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class UserAchievement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne @JoinColumn(name = "user_id", nullable = false) private User user;
    @ManyToOne @JoinColumn(name = "achievement_id", nullable = false) private Achievement achievement;
    private LocalDateTime earnedAt;

    public Long getId() { return id; } public void setId(Long i) { this.id = i; }
    public User getUser() { return user; } public void setUser(User u) { this.user = u; }
    public Achievement getAchievement() { return achievement; } public void setAchievement(Achievement a) { this.achievement = a; }
    public LocalDateTime getEarnedAt() { return earnedAt; } public void setEarnedAt(LocalDateTime e) { this.earnedAt = e; }
}
