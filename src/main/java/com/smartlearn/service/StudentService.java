package com.smartlearn.service;

import com.smartlearn.entity.Student;
import com.smartlearn.entity.User;
import com.smartlearn.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RecommendationService recommendationService;

    // =========================
    // ✅ SAVE STUDENT + AI LOGIC
    // =========================
    public Student saveStudent(Student student) {

        // 🔥 AI Recommendation
        recommendationService.generateRecommendation(student);

        return studentRepository.save(student);
    }

    // =========================
    // ✅ GET ALL STUDENTS
    // =========================
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // =========================
    // ✅ GET BY ID
    // =========================
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // =========================
    // 🔐 GET STUDENT BY EMAIL (LOGIN)
    // =========================
    public Student getStudentByEmail(String email) {
        return studentRepository.findByEmail(email).orElse(null);
    }

    // =========================
    // 🔐 GET STUDENT BY USER
    // =========================
    public Student getStudentByUser(User user) {
        return studentRepository.findByUser(user).orElse(null);
    }

    // =========================
    // ✅ UPDATE STUDENT
    // =========================
    public Student updateStudent(Student student) {

        // 🔥 Recalculate AI
        recommendationService.generateRecommendation(student);

        return studentRepository.save(student);
    }

    // =========================
    // ✅ DELETE
    // =========================
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // =========================
    // 📊 DASHBOARD ANALYTICS
    // =========================

    public long getTotalStudents() {
        return studentRepository.count();
    }

    public long getBeginnerCount() {
        return studentRepository.countByLevel("Beginner");
    }

    public long getIntermediateCount() {
        return studentRepository.countByLevel("Intermediate");
    }

    public long getAdvancedCount() {
        return studentRepository.countByLevel("Advanced");
    }

    public double getAverageMarks() {
        Double avg = studentRepository.findAverageMarks();
        return (avg != null) ? avg : 0.0;
    }
}