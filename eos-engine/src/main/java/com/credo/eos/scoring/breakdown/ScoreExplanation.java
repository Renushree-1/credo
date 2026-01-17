package com.credo.eos.scoring.breakdown;

import com.credo.eos.scoring.DimensionScore;
import com.credo.eos.scoring.ReadinessCategory;

import java.util.List;

public class ScoreExplanation {

    private final ReadinessCategory readiness;
    private final List<DimensionScore> dimensionScores;

    public ScoreExplanation(
            ReadinessCategory readiness,
            List<DimensionScore> dimensionScores
    ) {
        this.readiness = readiness;
        this.dimensionScores = dimensionScores;
    }

    public ReadinessCategory getReadiness() {
        return readiness;
    }

    public List<DimensionScore> getDimensionScores() {
        return dimensionScores;
    }
}
