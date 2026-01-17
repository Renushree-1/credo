package com.credo.eos.ai.signals;

import java.util.List;

public class SemanticSignal {

    private final boolean correct;
    private final double confidenceScore;
    private final double semanticSimilarity;
    private final List<String> matchedKeywords;
    private final List<String> missingKeywords;
    private final String feedbackHint;

    public SemanticSignal(
            boolean correct,
            double confidenceScore,
            double semanticSimilarity,
            List<String> matchedKeywords,
            List<String> missingKeywords,
            String feedbackHint
    ) {
        this.correct = correct;
        this.confidenceScore = confidenceScore;
        this.semanticSimilarity = semanticSimilarity;
        this.matchedKeywords = matchedKeywords;
        this.missingKeywords = missingKeywords;
        this.feedbackHint = feedbackHint;
    }

    public boolean isCorrect() {
        return correct;
    }

    public double getConfidenceScore() {
        return confidenceScore;
    }

    public double getSemanticSimilarity() {
        return semanticSimilarity;
    }

    public List<String> getMatchedKeywords() {
        return matchedKeywords;
    }

    public List<String> getMissingKeywords() {
        return missingKeywords;
    }

    public String getFeedbackHint() {
        return feedbackHint;
    }
}
