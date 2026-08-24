package com.skillforge.backend.entity;
import jakarta.persistence.*;

@Entity
public class Achievement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(unique = true, nullable = false) private String code;
    private String name;
    private String description;
    private String icon;
    private String requirement;

    public Achievement() {}
    public Achievement(String code, String name, String description, String icon, String requirement) {
        this.code = code; this.name = name; this.description = description; this.icon = icon; this.requirement = requirement;
    }

    public Long getId() { return id; } public void setId(Long i) { this.id = i; }
    public String getCode() { return code; } public void setCode(String c) { this.code = c; }
    public String getName() { return name; } public void setName(String n) { this.name = n; }
    public String getDescription() { return description; } public void setDescription(String d) { this.description = d; }
    public String getIcon() { return icon; } public void setIcon(String i) { this.icon = i; }
    public String getRequirement() { return requirement; } public void setRequirement(String r) { this.requirement = r; }
}
