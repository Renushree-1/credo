package com.credo.eos.orchestrator.proctoring;

import java.time.Instant;

public class ProctoringEvent {

    private final ProctoringViolationType type;
    private final Instant timestamp;

    public ProctoringEvent(ProctoringViolationType type) {
        this.type = type;
        this.timestamp = Instant.now();
    }

    public ProctoringViolationType getType() {
        return type;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
