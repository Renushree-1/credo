package com.credo.eos.orchestrator.adaptivelogic;

import com.credo.eos.scoring.ReadinessCategory;
import org.springframework.stereotype.Component;

@Component
public class DifficultyResolver {

    public static final String EASY = "EASY";
    public static final String MEDIUM = "MEDIUM";
    public static final String HARD = "HARD";

    public String resolve(ReadinessCategory category) {

        return switch (category) {
            case INDUSTRY_READY -> HARD;
            case ADVANCED -> MEDIUM;
            case INTERMEDIATE -> MEDIUM;
            case BASIC -> EASY;
            case NOT_READY -> EASY;
        };
    }
}
