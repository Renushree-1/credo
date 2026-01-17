package com.credo.eos.ai.speech;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SpeechToTextService {

    private static final Logger log =
            LoggerFactory.getLogger(SpeechToTextService.class);

    public String listenAndTranscribe(byte[] audioInput) {

        if (audioInput == null || audioInput.length == 0) {
            log.warn("[STT] Empty audio input received");
            return "";
        }

        log.info(
                "[AI LISTENING] Received audio input ({} bytes)",
                audioInput.length
        );

        // Phase 3: simulated speech-to-text
        return "simulated student response";
    }
}
