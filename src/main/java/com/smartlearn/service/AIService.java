package com.smartlearn.service;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    public String getAIRecommendation(String level) {

        if (level.equals("Advanced")) {
            return "Focus on System Design, Microservices, and Cloud.";
        } else if (level.equals("Intermediate")) {
            return "Practice DSA and build real-world projects.";
        } else {
            return "Start with fundamentals and basic coding.";
        }
    }
}