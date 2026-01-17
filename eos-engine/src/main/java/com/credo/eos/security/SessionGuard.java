package com.credo.eos.security;

import com.credo.eos.exception.IllegalSessionStateException;
import com.credo.eos.session.AssessmentSession;
import com.credo.eos.session.SessionState;
import org.springframework.stereotype.Component;

@Component
public class SessionGuard {

    public void validateActiveSession(AssessmentSession session) {
        if (session.getState() != SessionState.ACTIVE) {
            throw new IllegalSessionStateException(
                    "Session is not active"
            );
        }
    }
}
