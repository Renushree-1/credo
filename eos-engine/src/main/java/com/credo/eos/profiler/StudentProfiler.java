package com.credo.eos.profiler;

import org.springframework.stereotype.Service;

@Service
public class StudentProfiler {

    public StudentContext initializeContext(
            String studentId,
            String domain
    ) {
        return new StudentContext(studentId, domain);
    }

    public void updateProfile(
            StudentContext context,
            boolean answerCorrect
    ) {
        context.recordAnswer(answerCorrect);
    }
}

