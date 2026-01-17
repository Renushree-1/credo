package com.credo.eos.orchestrator.proctoring.rules;

import com.credo.eos.orchestrator.proctoring.*;
import org.springframework.stereotype.Component;

@Component
public class CameraRule {

    public ProctoringEvent evaluate(boolean cameraOn) {
        return cameraOn
                ? null
                : new ProctoringEvent(
                        ProctoringViolationType.CAMERA_OFF
                  );
    }
}
