package com.credo.eos.dto;

public class StartSessionRequest {

    private String studentId;
    private String domain;

    public StartSessionRequest() {
    }

    public StartSessionRequest(String studentId, String domain) {
        this.studentId = studentId;
        this.domain = domain;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDomain() {
        return domain;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }
}
