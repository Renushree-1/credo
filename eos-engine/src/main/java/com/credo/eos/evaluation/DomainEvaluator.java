package com.credo.eos.evaluation;

import com.credo.eos.ai.signals.SemanticSignal;
import com.credo.eos.scoring.DimensionScore;
import com.credo.eos.scoring.DimensionType;
import org.springframework.stereotype.Component;

@Component
public class DomainEvaluator implements Evaluator {

    @Override
    public DimensionScore evaluate(SemanticSignal signal) {
        double score = signal.isCorrect()
                ? signal.getSemanticSimilarity() * 10
                : signal.getSemanticSimilarity() * 5;

        return new DimensionScore(
                DimensionType.DOMAIN,
                clamp(score),
                signal.isCorrect()
                        ? "Technically correct"
                        : "Conceptual gaps present"
        );
    }

    private double clamp(double value) {
        return Math.min(10, Math.max(0, value));
    }
}
