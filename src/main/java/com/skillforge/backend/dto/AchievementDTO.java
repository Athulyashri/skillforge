package com.skillforge.backend.dto;
public class AchievementDTO {
    private Long id;
    private String code;
    private String name;
    private String description;
    private String icon;
    private String earnedAt;

    public Long getId() { return id; } public void setId(Long i) { this.id = i; }
    public String getCode() { return code; } public void setCode(String c) { this.code = c; }
    public String getName() { return name; } public void setName(String n) { this.name = n; }
    public String getDescription() { return description; } public void setDescription(String d) { this.description = d; }
    public String getIcon() { return icon; } public void setIcon(String i) { this.icon = i; }
    public String getEarnedAt() { return earnedAt; } public void setEarnedAt(String e) { this.earnedAt = e; }
}
