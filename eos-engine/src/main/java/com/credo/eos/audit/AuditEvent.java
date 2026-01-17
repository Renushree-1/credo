package com.credo.eos.audit;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "audit_logs")
public class AuditEvent {

    @Id
    private String auditId;

    private String sessionId;
    private String actor;
    private String action;
    private Instant timestamp;

    @Lob
    private String metadataJson;

    protected AuditEvent() {}

    public AuditEvent(
            String sessionId,
            String actor,
            String action,
            Map<String, Object> metadata
    ) {
        this.auditId = UUID.randomUUID().toString();
        this.sessionId = sessionId;
        this.actor = actor;
        this.action = action;
        this.timestamp = Instant.now();
        this.metadataJson = metadata.toString();
    }

    public String getAuditId() {
        return auditId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getActor() {
        return actor;
    }

    public String getAction() {
        return action;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getMetadataJson() {
        return metadataJson;
    }
}
