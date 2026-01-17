package com.credo.eos.evaluation;

import com.credo.eos.ai.signals.SemanticSignal;
import com.credo.eos.scoring.DimensionScore;
import com.credo.eos.scoring.DimensionType;
import org.springframework.stereotype.Component;

@Component
public class CommunicationEvaluator implements Evaluator {

    @Override
    public DimensionScore evaluate(SemanticSignal signal) {
        double score = signal.getConfidenceScore() * 10;

        return new DimensionScore(
                DimensionType.COMMUNICATION,
                clamp(score),
                score > 6
                        ? "Clear and well-articulated"
                        : "Needs clearer explanation"
        );
    }

    private double clamp(double value) {
        return Math.min(10, Math.max(0, value));
    }
}
