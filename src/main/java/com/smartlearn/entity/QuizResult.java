package com.smartlearn.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class QuizResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;
    private int score;
    private int totalQuestions;
    private double percentage;
    private String level;

    @Column(length = 1000)
    private String recommendation;

    // 🔥 NEW FIELD (VERY IMPORTANT)
    private String recommendedCourse;

    private LocalDateTime attemptDate;

    // =========================
    // ✅ GETTERS
    // =========================

    public Long getId() { return id; }

    public String getStudentName() { return studentName; }

    public int getScore() { return score; }

    public int getTotalQuestions() { return totalQuestions; }

    public double getPercentage() { return percentage; }

    public String getLevel() { return level; }

    public String getRecommendation() { return recommendation; }

    public String getRecommendedCourse() { return recommendedCourse; }

    public LocalDateTime getAttemptDate() { return attemptDate; }

    // =========================
    // ✅ SETTERS
    // =========================

    public void setId(Long id) { this.id = id; }

    public void setStudentName(String studentName) { this.studentName = studentName; }

    public void setScore(int score) { this.score = score; }

    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }

    public void setPercentage(double percentage) { this.percentage = percentage; }

    public void setLevel(String level) { this.level = level; }

    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }

    public void setRecommendedCourse(String recommendedCourse) {
        this.recommendedCourse = recommendedCourse;
    }

    public void setAttemptDate(LocalDateTime attemptDate) { this.attemptDate = attemptDate; }
}