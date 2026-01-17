package com.credo.eos.ai.prompts;

import java.util.Map;

public class QuestionPrompt {

    private QuestionPrompt() {}

    public static String buildQuestionPrompt(
            String domain,
            String difficulty,
            String cognitiveLevel,
            Map<String, Object> studentContext
    ) {
        return """
        You are EOS, an AI-powered adaptive assessment engine.

        Generate exactly ONE interview-style question.

        Constraints:
        - Domain: %s
        - Difficulty: %s
        - Cognitive Level: %s
        - Student Context: %s

        Rules:
        - No MCQs
        - No hints
        - Clear expected answer
        - Technical and interview-oriented

        Respond ONLY in JSON:
        {
          "question": "...",
          "expectedAnswer": "...",
          "keywords": ["k1","k2"],
          "maxScore": 10
        }
        """.formatted(
                domain,
                difficulty,
                cognitiveLevel,
                studentContext
        );
    }
}
