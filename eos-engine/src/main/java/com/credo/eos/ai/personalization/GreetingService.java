package com.credo.eos.ai.personalization;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class GreetingService {

    public String generateGreeting(String studentName, String domain) {

        String safeName =
                StringUtils.hasText(studentName)
                        ? studentName
                        : "Student";

        String safeDomain =
                StringUtils.hasText(domain)
                        ? domain
                        : "technical";

        return String.format(
                "Hi %s. Welcome to your %s assessment. Let's begin.",
                safeName,
                safeDomain
        );
    }
}
