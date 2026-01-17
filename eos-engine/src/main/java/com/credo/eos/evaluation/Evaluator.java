package com.credo.eos.evaluation;

import com.credo.eos.ai.signals.SemanticSignal;
import com.credo.eos.scoring.DimensionScore;

public interface Evaluator {
    DimensionScore evaluate(SemanticSignal signal);
}
