package com.credo.eos.ai.speech;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class TextToSpeechService {

    private static final Logger log =
            LoggerFactory.getLogger(TextToSpeechService.class);

    public void speak(String text) {

        if (!StringUtils.hasText(text)) {
            log.warn("[TTS] Empty text received");
            return;
        }

        // Phase 3: simulated TTS output
        log.info("[AI SPEAKING] {}", text);

        /*
         * Future integrations:
         * - Azure Speech
         * - Google TTS
         * - Amazon Polly
         */
    }
}
