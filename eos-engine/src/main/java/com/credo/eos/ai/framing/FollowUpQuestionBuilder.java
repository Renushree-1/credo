package com.credo.eos.ai.framing;

import org.springframework.stereotype.Component;

@Component
public class FollowUpQuestionBuilder {

    public String buildFollowUp(
            String previousQuestion,
            String studentAnswer,
            String difficulty
    ) {
        return String.format(
                "You mentioned \"%s\" earlier. Can you elaborate further at a %s level?",
                studentAnswer,
                difficulty
        );
    }
}
