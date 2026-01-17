package com.credo.eos.audit;

import com.credo.eos.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

@Service
public class AuditLogger {

    private final AuditLogRepository repository;

    public AuditLogger(AuditLogRepository repository) {
        this.repository = repository;
    }

    public void log(AuditEvent event) {
        repository.save(event);
    }
}
