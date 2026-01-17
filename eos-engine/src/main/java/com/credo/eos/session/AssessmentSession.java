package com.credo.eos.session;

import com.credo.eos.scoring.ReadinessCategory;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "assessment_sessions")
public class AssessmentSession {

    @Id
    @Column(name = "session_id", nullable = false, updatable = false)
    private String sessionId;

    @Column(nullable = false)
    private String studentId;

    @Column(nullable = false)
    private String domain;

    @Column(nullable = false)
    private Instant startedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SessionState state;

    @Enumerated(EnumType.STRING)
    private ReadinessCategory finalReadiness;

    protected AssessmentSession() {
        // JPA only
    }

    public AssessmentSession(String studentId, String domain) {
        this.sessionId = UUID.randomUUID().toString();
        this.studentId = studentId;
        this.domain = domain;
        this.startedAt = Instant.now();
        this.state = SessionState.CREATED;
    }

    /* =========================
       Lifecycle methods
       ========================= */

    public void activate() {
        this.state = SessionState.ACTIVE;
    }

    public void complete(ReadinessCategory readiness) {
        this.state = SessionState.COMPLETED;
        this.finalReadiness = readiness;
    }

    public void terminate() {
        this.state = SessionState.TERMINATED;
    }

    /* =========================
       Getters
       ========================= */

    public String getSessionId() {
        return sessionId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDomain() {
        return domain;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public SessionState getState() {
        return state;
    }

    public ReadinessCategory getFinalReadiness() {
        return finalReadiness;
    }
}
