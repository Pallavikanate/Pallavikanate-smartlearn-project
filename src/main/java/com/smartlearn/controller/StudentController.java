package com.smartlearn.controller;

import com.smartlearn.entity.Student;
import com.smartlearn.entity.User;
import com.smartlearn.repository.UserRepository;
import com.smartlearn.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private UserRepository userRepository; // 🔥 NEW

    // =========================
    // ✅ SHOW REGISTER PAGE
    // =========================
    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    // =========================
    // 🔥 SAVE STUDENT + CREATE LOGIN
    // =========================
    @PostMapping("/saveStudent")
    public String saveStudent(@ModelAttribute Student student) {

        // 🔐 CREATE USER ACCOUNT
        User user = new User();
        user.setName(student.getName());
        user.setEmail(student.getEmail());
        user.setPassword("1234"); // default password
        user.setRole("STUDENT");

        // 💾 SAVE USER
        userRepository.save(user);

        // 🔗 LINK USER WITH STUDENT
        student.setUser(user);

        // 🤖 SAVE STUDENT WITH AI LOGIC
        studentService.saveStudent(student);

        return "redirect:/login"; // 🔥 go to login after register
    }

    // =========================
    // ✅ SHOW STUDENTS
    // =========================
    @GetMapping("/students")
    public String showStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students";
    }
}