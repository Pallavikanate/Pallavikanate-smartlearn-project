package com.smartlearn.repository;

import com.smartlearn.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

    // 🔥 SAFE VERSION (BEST PRACTICE)
    Optional<Course> findByTitle(String title);
}