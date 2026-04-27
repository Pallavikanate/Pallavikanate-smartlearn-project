package com.smartlearn.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    // 🔥 NEW → store uploaded file names
    private String videoFileName;
    private String notesFileName;

    // =========================
    // ✅ CONSTRUCTOR
    // =========================
    public Course() {}

    // =========================
    // ✅ GETTERS
    // =========================
    public Long getId() { return id; }

    public String getTitle() { return title; }

    public String getDescription() { return description; }

    public String getVideoFileName() { return videoFileName; }

    public String getNotesFileName() { return notesFileName; }

    // =========================
    // ✅ SETTERS
    // =========================
    public void setId(Long id) { this.id = id; }

    public void setTitle(String title) { this.title = title; }

    public void setDescription(String description) { this.description = description; }

    public void setVideoFileName(String videoFileName) {
        this.videoFileName = videoFileName;
    }

    public void setNotesFileName(String notesFileName) {
        this.notesFileName = notesFileName;
    }
}