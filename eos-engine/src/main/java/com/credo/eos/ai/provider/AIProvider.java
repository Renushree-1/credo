package com.credo.eos.ai.provider;

import com.credo.eos.ai.signals.SemanticSignal;

public interface AIProvider {

    String generateQuestion(String prompt);

    SemanticSignal analyzeAnswer(
            String question,
            String expectedAnswer,
            String studentAnswer
    );
}
