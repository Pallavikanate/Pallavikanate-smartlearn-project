package com.smartlearn.repository;

import com.smartlearn.entity.Student;
import com.smartlearn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // 🔐 Used for login mapping
    Optional<Student> findByEmail(String email);

    // 🔐 NEW: find student by user (VERY IMPORTANT)
    Optional<Student> findByUser(User user);

    // =========================
    // 📊 ANALYTICS
    // =========================

    long countByLevel(String level);

    @Query("SELECT AVG(s.marks) FROM Student s")
    Double findAverageMarks();
}