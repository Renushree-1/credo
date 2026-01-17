package com.credo.eos.orchestrator.adaptivelogic.hints;

import com.credo.eos.scoring.ReadinessCategory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class HintEngine {

    public HintPolicy decideHint(
            ReadinessCategory category,
            int incorrectStreak
    ) {
        if (category == ReadinessCategory.INDUSTRY_READY) {
            return HintPolicy.NONE;
        }

        if (incorrectStreak >= 3) {
            return HintPolicy.GUIDED;
        }

        if (incorrectStreak == 2) {
            return HintPolicy.LIGHT;
        }

        return HintPolicy.NONE;
    }

    public String generateHint(
            HintPolicy policy,
            String concept
    ) {
        if (!StringUtils.hasText(concept)) {
            return "";
        }

        return switch (policy) {
            case LIGHT ->
                    "Focus on the fundamental idea behind " + concept + ".";
            case GUIDED ->
                    "Recall how " + concept +
                    " is typically defined and applied in practice.";
            case NONE -> "";
        };
    }
}
