package com.credo.eos.evaluation;

import com.credo.eos.ai.provider.AIProvider;
import com.credo.eos.ai.signals.SemanticSignal;
import com.credo.eos.scoring.DimensionScore;
import org.springframework.stereotype.Service;
import com.credo.eos.scoring.DimensionType;

import java.util.List;

@Service
public class AnswerEvaluationService {

    private final AIProvider aiProvider;
    private final List<Evaluator> evaluators;

    public AnswerEvaluationService(
            AIProvider aiProvider,
            List<Evaluator> evaluators
    ) {
        this.aiProvider = aiProvider;
        this.evaluators = evaluators;
    }

    public List<DimensionScore> evaluate(
            String question,
            String expectedAnswer,
            String studentAnswer
    ) {
        SemanticSignal signal =
                aiProvider.analyzeAnswer(
                        question,
                        expectedAnswer,
                        studentAnswer
                );

        return evaluators.stream()
                .map(e -> e.evaluate(signal))
                .toList();
    }
    
}
