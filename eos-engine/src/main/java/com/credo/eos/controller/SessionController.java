package com.credo.eos.controller;

import com.credo.eos.dto.StartSessionRequest;
import com.credo.eos.session.AssessmentSession;
import com.credo.eos.session.SessionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/session")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @PostMapping("/start")
    public AssessmentSession startSession(
            @RequestBody StartSessionRequest request
    ) {
        return sessionService.startSession(
                request.getStudentId(),
                request.getDomain()
        );
    }

    @GetMapping("/{sessionId}")
    public AssessmentSession getSession(
            @PathVariable String sessionId
    ) {
        return sessionService.getSession(sessionId);
    }

    @PostMapping("/{sessionId}/terminate")
    public void terminateSession(
            @PathVariable String sessionId
    ) {
        sessionService.terminateSession(sessionId);
    }
}
