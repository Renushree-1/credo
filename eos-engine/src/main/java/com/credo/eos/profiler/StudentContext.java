package com.credo.eos.profiler;

import java.time.Instant;

public class StudentContext {

    private final String studentId;
    private final String domain;

    private double baselineSkillLevel;
    private double currentSkillLevel;

    private int questionsAnswered;
    private int correctAnswers;

    private final Instant initializedAt;

    public StudentContext(String studentId, String domain) {
        this.studentId = studentId;
        this.domain = domain;
        this.baselineSkillLevel = 5.0; // neutral starting point
        this.currentSkillLevel = 5.0;
        this.questionsAnswered = 0;
        this.correctAnswers = 0;
        this.initializedAt = Instant.now();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDomain() {
        return domain;
    }

    public double getBaselineSkillLevel() {
        return baselineSkillLevel;
    }

    public double getCurrentSkillLevel() {
        return currentSkillLevel;
    }

    public int getQuestionsAnswered() {
        return questionsAnswered;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public Instant getInitializedAt() {
        return initializedAt;
    }
    public double getAccuracy() {
    if (questionsAnswered == 0) return 0.0;
    return (double) correctAnswers / questionsAnswered;
    }

    /* ===== Runtime Updates ===== */

    public void recordAnswer(boolean correct) {
        questionsAnswered++;
        if (correct) {
            correctAnswers++;
            currentSkillLevel += 0.3;
        } else {
            currentSkillLevel -= 0.2;
        }

        // Clamp skill level between 1 and 10
        currentSkillLevel = Math.max(1.0, Math.min(10.0, currentSkillLevel));
    }
}
