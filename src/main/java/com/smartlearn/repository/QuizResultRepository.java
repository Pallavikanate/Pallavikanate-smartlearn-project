package com.smartlearn.repository;

import com.smartlearn.entity.QuizResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizResultRepository extends JpaRepository<QuizResult, Long> {

    // ✅ ADD THIS METHOD
    List<QuizResult> findByStudentName(String studentName);
}