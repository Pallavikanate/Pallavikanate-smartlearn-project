package com.smartlearn.controller;

import com.smartlearn.entity.Course;
import com.smartlearn.entity.Student;
import com.smartlearn.repository.CourseRepository;
import com.smartlearn.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@Controller
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    // =========================
    // ✅ SHOW ALL COURSES
    // =========================
    @GetMapping("/courses")
    public String showCourses(Model model) {

        List<Course> courses = courseRepository.findAll();

        if (courses.isEmpty()) {
            model.addAttribute("message", "No courses available");
        }

        model.addAttribute("courses", courses);
        return "courses";
    }

    // =========================
    // ✅ COURSE DETAILS (LOGIN SAFE)
    // =========================
    @GetMapping("/course/{id}")
    public String viewCourse(@PathVariable Long id, Model model, Principal principal) {

        // 🔹 Get course safely
        Optional<Course> courseOpt = courseRepository.findById(id);

        if (courseOpt.isEmpty()) {
            return "redirect:/courses";
        }

        // 🔐 Check login
        if (principal == null) {
            return "redirect:/login";
        }

        String email = principal.getName();

        // 🔹 Get student safely
        Optional<Student> studentOpt = studentRepository.findByEmail(email);

        if (studentOpt.isEmpty()) {
            return "redirect:/students";
        }

        Student student = studentOpt.get();

        model.addAttribute("course", courseOpt.get());
        model.addAttribute("studentId", student.getId());

        return "course-details";
    }

    // =========================
    // 🔥 AI RECOMMENDED COURSE
    // =========================
    @GetMapping("/recommended-course/{studentId}")
    public String goToRecommended(@PathVariable Long studentId) {

        Optional<Student> studentOpt = studentRepository.findById(studentId);

        if (studentOpt.isEmpty()) {
            return "redirect:/courses";
        }

        Student student = studentOpt.get();

        if (student.getRecommendedCourse() == null) {
            return "redirect:/courses";
        }

        // 🔹 IMPORTANT: NO Optional.ofNullable here
        Optional<Course> courseOpt =
                courseRepository.findByTitle(student.getRecommendedCourse());

        if (courseOpt.isEmpty()) {
            return "redirect:/courses";
        }

        return "redirect:/course/" + courseOpt.get().getId();
    }
}