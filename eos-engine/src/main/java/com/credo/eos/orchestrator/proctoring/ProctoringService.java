package com.credo.eos.orchestrator.proctoring;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ProctoringService {

    private static final int MAX_VIOLATIONS = 3;

    // sessionId → violations
    private final Map<String, List<ProctoringEvent>> violations =
            new ConcurrentHashMap<>();

    public void record(String sessionId, ProctoringEvent event) {
        violations
                .computeIfAbsent(sessionId, id -> new ArrayList<>())
                .add(event);
    }

    public int getViolationCount(String sessionId) {
        return violations
                .getOrDefault(sessionId, List.of())
                .size();
    }

    public boolean shouldTerminateSession(String sessionId) {
        return getViolationCount(sessionId) >= MAX_VIOLATIONS;
    }

    public List<ProctoringEvent> getEvents(String sessionId) {
        return List.copyOf(
                violations.getOrDefault(sessionId, List.of())
        );
    }
}
