package com.credo.eos.orchestrator.questionbank;

import java.util.List;

public class Question {

    private final String question;
    private final String expectedAnswer;
    private final List<String> keywords;
    private final int maxScore;
    private final String difficulty;

    public Question(
            String question,
            String expectedAnswer,
            List<String> keywords,
            int maxScore,
            String difficulty
    ) {
        this.question = question;
        this.expectedAnswer = expectedAnswer;
        this.keywords = keywords;
        this.maxScore = maxScore;
        this.difficulty = difficulty;
    }

    public String getQuestion() {
        return question;
    }

    public String getExpectedAnswer() {
        return expectedAnswer;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public String getDifficulty() {
        return difficulty;
    }
}
