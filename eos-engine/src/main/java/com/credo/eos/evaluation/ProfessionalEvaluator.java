package com.credo.eos.evaluation;

import com.credo.eos.ai.signals.SemanticSignal;
import com.credo.eos.scoring.DimensionScore;
import com.credo.eos.scoring.DimensionType;
import org.springframework.stereotype.Component;

@Component
public class ProfessionalEvaluator implements Evaluator {

    @Override
    public DimensionScore evaluate(SemanticSignal signal) {
        double score =
                (signal.getSemanticSimilarity()
                        + signal.getConfidenceScore()) * 5;

        return new DimensionScore(
                DimensionType.PROFESSIONAL,
                clamp(score),
                score > 6
                        ? "Industry-appropriate response"
                        : "Needs more professional framing"
        );
    }

    private double clamp(double value) {
        return Math.min(10, Math.max(0, value));
    }
}
