package com.smartlearn.controller;

import com.smartlearn.entity.Quiz;
import com.smartlearn.entity.QuizResult;
import com.smartlearn.entity.Student;
import com.smartlearn.repository.QuizRepository;
import com.smartlearn.repository.QuizResultRepository;
import com.smartlearn.service.RecommendationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Controller
public class QuizController {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuizResultRepository quizResultRepository;

    @Autowired
    private RecommendationService recommendationService;

    // =========================
    // ✅ SHOW QUIZ PAGE
    // =========================
    @GetMapping("/quiz")
    public String showQuiz(Model model) {

        List<Quiz> quizList = quizRepository.findAll();

        model.addAttribute("quizList", quizList);

        return "quiz";
    }

    // =========================
    // ✅ SUBMIT QUIZ (AI LOGIC INTEGRATED)
    // =========================
    @PostMapping("/quiz/submit")
    public String submitQuiz(@RequestParam String studentName,
                             @RequestParam Map<String, String> answers,
                             Model model) {

        List<Quiz> questions = quizRepository.findAll();

        int score = 0;

        // 🔥 CALCULATE SCORE
        for (Quiz q : questions) {
            String selected = answers.get(String.valueOf(q.getId()));

            if (selected != null && selected.equals(q.getCorrectAnswer())) {
                score++;
            }
        }

        int total = questions.size();
        double percentage = (score * 100.0) / total;

        // =========================
        // 🔥 AI LOGIC (SMARTLEARN CORE)
        // =========================
        Student student = new Student();
        student.setMarks((int) percentage); // using percentage

        // 🔥 Apply AI Recommendation
        recommendationService.generateRecommendation(student);

        // =========================
        // ✅ SAVE RESULT
        // =========================
        QuizResult result = new QuizResult();
        result.setStudentName(studentName);
        result.setScore(score);
        result.setTotalQuestions(total);
        result.setPercentage(percentage);

        // 🔥 AI OUTPUT
        result.setLevel(student.getLevel());
        result.setRecommendation(student.getRecommendation());

        result.setAttemptDate(LocalDateTime.now());

        quizResultRepository.save(result);

        // =========================
        // ✅ SEND TO UI
        // =========================
        model.addAttribute("result", result);

        return "result";
    }
}