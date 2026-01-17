package com.credo.eos.dto;

public class AssessmentResponse {

    private String sessionId;
    private String readinessCategory;
    private String message;

    public AssessmentResponse() {
    }

    public AssessmentResponse(
            String sessionId,
            String readinessCategory,
            String message
    ) {
        this.sessionId = sessionId;
        this.readinessCategory = readinessCategory;
        this.message = message;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getReadinessCategory() {
        return readinessCategory;
    }

    public String getMessage() {
        return message;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setReadinessCategory(String readinessCategory) {
        this.readinessCategory = readinessCategory;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
