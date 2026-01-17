package com.credo.eos.session;

import com.credo.eos.exception.IllegalSessionStateException;
import com.credo.eos.scoring.ReadinessCategory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SessionService {

    private final Map<String, AssessmentSession> sessions =
            new ConcurrentHashMap<>();

    public AssessmentSession startSession(String studentId, String domain) {

        AssessmentSession session =
                new AssessmentSession(studentId, domain);

        session.activate();
        sessions.put(session.getSessionId(), session);

        return session;
    }

    public AssessmentSession getSession(String sessionId) {
        AssessmentSession session = sessions.get(sessionId);

        if (session == null) {
            throw new IllegalSessionStateException("Session not found");
        }
        return session;
    }

    public void completeSession(
            String sessionId,
            ReadinessCategory category
    ) {
        AssessmentSession session = getSession(sessionId);

        if (session.getState() != SessionState.ACTIVE) {
            throw new IllegalSessionStateException(
                    "Session not active"
            );
        }

        session.complete(category);
    }

    public void terminateSession(String sessionId) {
        AssessmentSession session = getSession(sessionId);
        session.terminate();
    }
}
