package com.smartlearn.controller;

import com.smartlearn.entity.Progress;
import com.smartlearn.repository.ProgressRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/progress") // ✅ cleaner base URL
public class ProgressController {

    @Autowired
    private ProgressRepository progressRepository;

    // =========================
    // ✅ UPDATE / SAVE PROGRESS
    // =========================
    @PostMapping("/update")
    public Progress updateProgress(@RequestBody Progress progress) {

        Progress existing = progressRepository
                .findByStudentIdAndCourseId(
                        progress.getStudentId(),
                        progress.getCourseId()
                )
                .orElse(null);

        if (existing != null) {
            existing.setProgress(progress.getProgress());
            return progressRepository.save(existing);
        }

        return progressRepository.save(progress);
    }

    // =========================
    // 🔥 GET SAVED PROGRESS
    // =========================
    @GetMapping("/{studentId}/{courseId}")
    public Progress getProgress(@PathVariable Long studentId,
                                @PathVariable Long courseId) {

        return progressRepository
                .findByStudentIdAndCourseId(studentId, courseId)
                .orElse(null);
    }
}