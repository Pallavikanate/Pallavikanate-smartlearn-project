package com.smartlearn.service;

import com.smartlearn.entity.Student;
import org.springframework.stereotype.Service;

@Service
public class RecommendationService {

    // =========================
    // ✅ TEXT RECOMMENDATION
    // =========================
    public String getRecommendation(int marks, String speed) {

        if (marks >= 80) {
            if ("Fast".equalsIgnoreCase(speed)) {
                return "Excellent! Jump to advanced system design and real projects.";
            }
            return "Excellent! Move to advanced topics.";
        }

        if (marks >= 50) {
            if ("Slow".equalsIgnoreCase(speed)) {
                return "Good progress. Revise concepts slowly and practice more.";
            }
            return "Good. Practice more problems.";
        }

        if ("Fast".equalsIgnoreCase(speed)) {
            return "You learn fast. Focus on clearing fundamentals quickly.";
        }

        return "Revise basics and retry.";
    }

    // =========================
    // ✅ COURSE RECOMMENDATION (SMART)
    // =========================
    public String recommendCourse(Student student) {

        int marks = student.getMarks();
        String speed = student.getLearningSpeed();

        if (marks < 40) {
            return "Java Basics Course";
        }

        if (marks < 70) {
            if ("Fast".equalsIgnoreCase(speed)) {
                return "DSA + Problem Solving Course";
            }
            return "Intermediate DSA Course";
        }

        if ("Slow".equalsIgnoreCase(speed)) {
            return "Advanced DSA Practice Course";
        }

        return "Advanced System Design Course";
    }

    // =========================
    // 🤖 MAIN AI METHOD
    // =========================
    public void generateRecommendation(Student student) {

        int marks = student.getMarks();
        String speed = student.getLearningSpeed();

        // 🔹 LEVEL (DATA CLASSIFICATION)
        if (marks < 40) {
            student.setLevel("Beginner");
        } else if (marks < 70) {
            student.setLevel("Intermediate");
        } else {
            student.setLevel("Advanced");
        }

        // 🔹 TEXT RECOMMENDATION
        student.setRecommendation(getRecommendation(marks, speed));

        // 🔹 COURSE RECOMMENDATION
        student.setRecommendedCourse(recommendCourse(student));
    }
}