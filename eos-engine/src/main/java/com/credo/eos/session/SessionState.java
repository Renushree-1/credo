package com.credo.eos.session;

public enum SessionState {

    CREATED,        // Session created but not started
    ACTIVE,         // Assessment in progress
    COMPLETED,      // Finished normally
    TERMINATED      // Force-stopped (proctoring / violation)
}
