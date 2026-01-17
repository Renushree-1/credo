package com.credo.eos.dto;

import com.credo.eos.orchestrator.questionbank.Question;

public class AnswerSubmitRequest {

    private Question question;
    private String studentAnswer;

    public AnswerSubmitRequest() {
    }

    public AnswerSubmitRequest(
            Question question,
            String studentAnswer
    ) {
        this.question = question;
        this.studentAnswer = studentAnswer;
    }

    public Question getQuestion() {
        return question;
    }

    public String getStudentAnswer() {
        return studentAnswer;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public void setStudentAnswer(String studentAnswer) {
        this.studentAnswer = studentAnswer;
    }
}
