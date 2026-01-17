package com.credo.eos.evaluation;

import com.credo.eos.ai.signals.SemanticSignal;
import com.credo.eos.scoring.DimensionScore;
import com.credo.eos.scoring.DimensionType;
import org.springframework.stereotype.Component;

@Component
public class CognitiveEvaluator implements Evaluator {

    @Override
    public DimensionScore evaluate(SemanticSignal signal) {
        double score = signal.getSemanticSimilarity() * 10;

        return new DimensionScore(
                DimensionType.COGNITIVE,
                clamp(score),
                score > 7
                        ? "Strong reasoning depth"
                        : "Answer lacks analytical depth"
        );
    }

    private double clamp(double value) {
        return Math.min(10, Math.max(0, value));
    }
}
