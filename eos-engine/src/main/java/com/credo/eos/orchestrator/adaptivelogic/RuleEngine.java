package com.credo.eos.orchestrator.adaptivelogic;

import com.credo.eos.scoring.ReadinessCategory;
import org.springframework.stereotype.Component;

@Component
public class RuleEngine {

    private static final int MAX_QUESTIONS = 10;
    private static final int MIN_QUESTIONS_IF_NOT_READY = 5;

    public boolean shouldContinue(
            int questionCount,
            ReadinessCategory category
    ) {
        if (questionCount >= MAX_QUESTIONS) {
            return false;
        }

        if (category == ReadinessCategory.NOT_READY
                && questionCount >= MIN_QUESTIONS_IF_NOT_READY) {
            return false;
        }

        return true;
    }
}
