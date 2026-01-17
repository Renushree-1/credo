package com.credo.eos.orchestrator.state_machine;

import com.credo.eos.exception.IllegalSessionStateException;
import org.springframework.stereotype.Component;

@Component
public class AssessmentFlowManager {

    public void validateTransition(
            AssessmentState current,
            AssessmentState next
    ) {
        if (current == AssessmentState.COMPLETED ||
            current == AssessmentState.TERMINATED) {
            throw new IllegalSessionStateException(
                    "Assessment already closed"
            );
        }

        if (current == AssessmentState.NOT_STARTED &&
            next != AssessmentState.IN_PROGRESS) {
            throw new IllegalSessionStateException(
                    "Assessment must start first"
            );
        }
    }
}
