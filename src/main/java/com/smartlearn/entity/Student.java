package com.smartlearn.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String course;
    private int marks;
    private String learningSpeed;

    // 🔥 AI FIELDS
    private String level;
    private String recommendation;

    @Column(name = "recommended_course")
    private String recommendedCourse;

    // 🔐 NEW: LINK WITH USER (LOGIN SYSTEM)
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // =========================
    // ✅ GETTERS
    // =========================

    public Long getId() { return id; }

    public String getName() { return name; }

    public String getEmail() { return email; }

    public String getCourse() { return course; }

    public int getMarks() { return marks; }

    public String getLearningSpeed() { return learningSpeed; }

    public String getLevel() { return level; }

    public String getRecommendation() { return recommendation; }

    public String getRecommendedCourse() { return recommendedCourse; }

    public User getUser() { return user; } // 🔐 NEW

    // =========================
    // ✅ SETTERS
    // =========================

    public void setId(Long id) { this.id = id; }

    public void setName(String name) { this.name = name; }

    public void setEmail(String email) { this.email = email; }

    public void setCourse(String course) { this.course = course; }

    public void setMarks(int marks) { this.marks = marks; }

    public void setLearningSpeed(String learningSpeed) { this.learningSpeed = learningSpeed; }

    public void setLevel(String level) { this.level = level; }

    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }

    public void setRecommendedCourse(String recommendedCourse) {
        this.recommendedCourse = recommendedCourse;
    }

    public void setUser(User user) { this.user = user; } // 🔐 NEW
}