package com.credo.eos.orchestrator.proctoring.rules;

import com.credo.eos.orchestrator.proctoring.ProctoringEvent;
import com.credo.eos.orchestrator.proctoring.ProctoringViolationType;
import org.springframework.stereotype.Component;

@Component
public class MicrophoneRule {
    public ProctoringEvent evaluate(boolean microphoneOn) {
        return microphoneOn
                ? null
                : new ProctoringEvent(
                        ProctoringViolationType.MICROPHONE_OFF
                  );
    }
}
