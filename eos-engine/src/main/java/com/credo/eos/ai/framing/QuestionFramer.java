package com.credo.eos.ai.framing;

import com.credo.eos.orchestrator.questionbank.Question;
import org.springframework.stereotype.Component;

@Component
public class QuestionFramer {

    public String frame(Question question) {
        return String.format(
                "Please answer the following (%s difficulty): %s",
                question.getDifficulty(),
                question.getQuestion()
        );
    }
}
