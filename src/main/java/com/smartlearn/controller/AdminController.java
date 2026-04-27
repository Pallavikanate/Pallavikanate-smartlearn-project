package com.smartlearn.controller;

import com.smartlearn.entity.Question;
import com.smartlearn.entity.Course;
import com.smartlearn.repository.QuestionRepository;
import com.smartlearn.repository.CourseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private CourseRepository courseRepository;

    // ===========================
    // ✅ ADMIN DASHBOARD
    // ===========================
    @GetMapping
    public String adminHome(Model model) {
        model.addAttribute("questions", questionRepository.findAll());
        model.addAttribute("courses", courseRepository.findAll());
        return "admin";
    }

    // ===========================
    // 🔹 QUESTION MANAGEMENT
    // ===========================

    @GetMapping("/add-question")
    public String addQuestionForm(Model model) {
        model.addAttribute("question", new Question());
        return "add-question";
    }

    @PostMapping("/save-question")
    public String saveQuestion(@ModelAttribute Question question) {
        questionRepository.save(question);
        return "redirect:/admin";
    }

    @GetMapping("/delete-question/{id}")
    public String deleteQuestion(@PathVariable Long id) {
        questionRepository.deleteById(id);
        return "redirect:/admin";
    }

    // ===========================
    // 🔥 COURSE MANAGEMENT (UPDATED)
    // ===========================

    // 👉 Show Add Course Form
    @GetMapping("/add-course")
    public String addCourseForm(Model model) {
        model.addAttribute("course", new Course());
        return "add-course";
    }

    // 👉 Save Course WITH FILE UPLOAD
    @PostMapping("/save-course")
    public String saveCourse(
            @ModelAttribute Course course,
            @RequestParam("videoFile") MultipartFile videoFile,
            @RequestParam("notesFile") MultipartFile notesFile
    ) throws IOException {

        // 🔥 Upload folder (auto create)
        String uploadDir = "uploads/";

        File uploadPath = new File(uploadDir);
        if (!uploadPath.exists()) {
            uploadPath.mkdirs();
        }

        // ======================
        // 🎥 SAVE VIDEO
        // ======================
        if (!videoFile.isEmpty()) {
            String videoName = System.currentTimeMillis() + "_" + videoFile.getOriginalFilename();
            videoFile.transferTo(new File(uploadDir + videoName));
            course.setVideoFileName(videoName);
        }

        // ======================
        // 📄 SAVE NOTES
        // ======================
        if (!notesFile.isEmpty()) {
            String notesName = System.currentTimeMillis() + "_" + notesFile.getOriginalFilename();
            notesFile.transferTo(new File(uploadDir + notesName));
            course.setNotesFileName(notesName);
        }

        courseRepository.save(course);

        return "redirect:/courses";
    }

    // 👉 Delete Course
    @GetMapping("/delete-course/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseRepository.deleteById(id);
        return "redirect:/admin";
    }
}