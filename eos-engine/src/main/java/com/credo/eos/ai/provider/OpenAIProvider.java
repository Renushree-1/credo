package com.credo.eos.ai.provider;

import com.credo.eos.ai.signals.SemanticSignal;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OpenAIProvider implements AIProvider {

    @Override
    public String generateQuestion(String prompt) {
        // Phase 6: simulated AI generation
        return """
        {
          "question": "Explain the concept of polymorphism in OOP.",
          "expectedAnswer": "Polymorphism allows objects to take multiple forms.",
          "keywords": ["polymorphism","inheritance","overriding"],
          "maxScore": 10
        }
        """;
    }

    @Override
    public SemanticSignal analyzeAnswer(
            String question,
            String expectedAnswer,
            String studentAnswer
    ) {
        if (studentAnswer == null || studentAnswer.isBlank()) {
            return new SemanticSignal(
                    false,
                    0.0,
                    0.0,
                    List.of(),
                    List.of("polymorphism", "inheritance"),
                    "No clear answer detected."
            );
        }

        boolean correct =
                studentAnswer.toLowerCase().contains("polymorphism");

        double similarity = correct ? 0.85 : 0.35;

        return new SemanticSignal(
                correct,
                similarity,
                similarity,
                List.of("polymorphism"),
                correct
                        ? List.of()
                        : List.of("inheritance", "overriding"),
                correct
                        ? "Good understanding demonstrated."
                        : "Mention inheritance and method overriding."
        );
    }
}
