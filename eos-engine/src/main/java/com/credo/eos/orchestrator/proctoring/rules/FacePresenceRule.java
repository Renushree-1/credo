package com.credo.eos.orchestrator.proctoring.rules;

import com.credo.eos.orchestrator.proctoring.ProctoringEvent;
import com.credo.eos.orchestrator.proctoring.ProctoringViolationType;
import org.springframework.stereotype.Component;

@Component
public class FacePresenceRule {

    public ProctoringEvent evaluate(int detectedFaces) {

        if (detectedFaces == 0) {
            return new ProctoringEvent(
                    ProctoringViolationType.NO_FACE
            );
        }

        if (detectedFaces > 1) {
            return new ProctoringEvent(
                    ProctoringViolationType.MULTIPLE_FACES
            );
        }

        return null;
    }
}
