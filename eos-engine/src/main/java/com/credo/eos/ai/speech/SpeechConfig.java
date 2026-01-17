package com.credo.eos.ai.speech;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpeechConfig {

    @Bean
    public String defaultSpeechLanguage() {
        return "en-IN";
    }

    @Bean
    public String defaultSpeechVoice() {
        return "neutral";
    }
}
