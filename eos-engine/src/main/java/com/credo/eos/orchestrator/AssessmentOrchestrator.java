package com.credo.eos.orchestrator;

import com.credo.eos.audit.AuditEvent;
import com.credo.eos.audit.AuditLogger;
import com.credo.eos.evaluation.AnswerEvaluationService;
import com.credo.eos.orchestrator.adaptivelogic.DifficultyResolver;
import com.credo.eos.orchestrator.adaptivelogic.RuleEngine;
import com.credo.eos.orchestrator.questionbank.Question;
import com.credo.eos.orchestrator.questionbank.QuestionSelector;
import com.credo.eos.orchestrator.state_machine.AssessmentFlowManager;
import com.credo.eos.orchestrator.state_machine.AssessmentState;
import com.credo.eos.scoring.ReadinessCategory;
import com.credo.eos.scoring.ScoringEngine;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AssessmentOrchestrator {

    private final QuestionSelector questionSelector;
    private final AnswerEvaluationService evaluationService;
    private final ScoringEngine scoringEngine;
    private final DifficultyResolver difficultyResolver;
    private final RuleEngine ruleEngine;
    private final AssessmentFlowManager flowManager;
    private final AuditLogger auditLogger;

    private final Map<String, AssessmentState> sessionStates =
            new ConcurrentHashMap<>();

    private final Map<String, Integer> questionCounts =
            new ConcurrentHashMap<>();

    public AssessmentOrchestrator(
            QuestionSelector questionSelector,
            AnswerEvaluationService evaluationService,
            ScoringEngine scoringEngine,
            DifficultyResolver difficultyResolver,
            RuleEngine ruleEngine,
            AssessmentFlowManager flowManager,
            AuditLogger auditLogger
    ) {
        this.questionSelector = questionSelector;
        this.evaluationService = evaluationService;
        this.scoringEngine = scoringEngine;
        this.difficultyResolver = difficultyResolver;
        this.ruleEngine = ruleEngine;
        this.flowManager = flowManager;
        this.auditLogger = auditLogger;
    }

    public Question nextQuestion(
            String sessionId,
            String domain,
            String cognitiveLevel,
            Map<String, Object> studentContext,
            ReadinessCategory lastCategory
    ) {
        AssessmentState current =
                sessionStates.getOrDefault(sessionId, AssessmentState.NOT_STARTED);

        flowManager.validateTransition(current, AssessmentState.IN_PROGRESS);
        sessionStates.put(sessionId, AssessmentState.IN_PROGRESS);

        String difficulty =
                lastCategory == null
                        ? "MEDIUM"
                        : difficultyResolver.resolve(lastCategory);

        questionCounts.merge(sessionId, 1, Integer::sum);

        return questionSelector.select(
                domain,
                difficulty,
                cognitiveLevel,
                studentContext
        );
    }

    public ReadinessCategory submitAnswer(
            String sessionId,
            Question question,
            String studentAnswer
    ) {
        flowManager.validateTransition(
                sessionStates.get(sessionId),
                AssessmentState.EVALUATING
        );

        sessionStates.put(sessionId, AssessmentState.EVALUATING);

        var scores = evaluationService.evaluate(
                question.getQuestion(),
                question.getExpectedAnswer(),
                studentAnswer
        );

        ReadinessCategory category = scoringEngine.score(scores);

        auditLogger.log(new AuditEvent(
                sessionId,
                "STUDENT",
                "ANSWER_EVALUATED",
                Map.of("readiness", category)
        ));

        int count = questionCounts.getOrDefault(sessionId, 0);

        if (!ruleEngine.shouldContinue(count, category)) {
            sessionStates.put(sessionId, AssessmentState.COMPLETED);
        }

        return category;
    }
}
