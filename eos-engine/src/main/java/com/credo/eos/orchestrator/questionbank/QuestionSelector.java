package com.credo.eos.orchestrator.questionbank;

import com.credo.eos.ai.prompts.QuestionPrompt;
import com.credo.eos.ai.provider.AIProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class QuestionSelector {

    private static final Logger log =
            LoggerFactory.getLogger(QuestionSelector.class);

    private final AIProvider aiProvider;

    public QuestionSelector(AIProvider aiProvider) {
        this.aiProvider = aiProvider;
    }

    public Question select(
            String domain,
            String difficulty,
            String cognitiveLevel,
            Map<String, Object> studentContext
    ) {
        String prompt = QuestionPrompt.buildQuestionPrompt(
                domain,
                difficulty,
                cognitiveLevel,
                studentContext
        );

        String aiResponse = aiProvider.generateQuestion(prompt);
        log.debug("[AI QUESTION RAW RESPONSE] {}", aiResponse);

        // Phase 4: deterministic fallback (parser comes later)
        return new Question(
                "Explain polymorphism in object-oriented programming.",
                "Ability of an object to take multiple forms.",
                List.of("polymorphism", "inheritance"),
                10,
                difficulty
        );
    }
}
