package com.credo.eos.repository;

import com.credo.eos.session.AssessmentSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssessmentSessionRepository
        extends JpaRepository<AssessmentSession, String> {
}
