package com.credo.eos.controller;

import com.credo.eos.orchestrator.proctoring.*;
import com.credo.eos.session.SessionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/proctoring")
public class ProctoringController {

    private final ProctoringService proctoringService;
    private final SessionService sessionService;

    public ProctoringController(
            ProctoringService proctoringService,
            SessionService sessionService
    ) {
        this.proctoringService = proctoringService;
        this.sessionService = sessionService;
    }

    @PostMapping("/{sessionId}/violation")
    public void reportViolation(
            @PathVariable String sessionId,
            @RequestParam ProctoringViolationType type
    ) {
        proctoringService.record(
                sessionId,
                new ProctoringEvent(type)
        );

        if (proctoringService.shouldTerminateSession(sessionId)) {
            sessionService.terminateSession(sessionId);
        }
    }
}
