package com.credo.eos.orchestrator.proctoring.rules;

import com.credo.eos.orchestrator.proctoring.ProctoringEvent;
import com.credo.eos.orchestrator.proctoring.ProctoringViolationType;
import org.springframework.stereotype.Component;

@Component
public class MovementRule {

    public ProctoringEvent evaluate(boolean excessiveMovement) {
        return excessiveMovement
                ? new ProctoringEvent(
                        ProctoringViolationType.EXCESSIVE_MOVEMENT
                  )
                : null;
    }
}

