package com.credo.eos.controller;

import com.credo.eos.orchestrator.AssessmentOrchestrator;
import com.credo.eos.orchestrator.questionbank.Question;
import com.credo.eos.scoring.ReadinessCategory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/assessment")
public class AssessmentController {

    private final AssessmentOrchestrator orchestrator;

    public AssessmentController(AssessmentOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @PostMapping("/{sessionId}/next")
    public Question nextQuestion(
            @PathVariable String sessionId,
            @RequestParam String domain,
            @RequestParam String cognitiveLevel,
            @RequestParam(required = false) ReadinessCategory lastCategory
    ) {
        Map<String, Object> studentContext = new HashMap<>();
        studentContext.put("lastCategory", lastCategory);

        return orchestrator.nextQuestion(
                sessionId,
                domain,
                cognitiveLevel,
                studentContext,
                lastCategory
        );
    }

    @PostMapping("/{sessionId}/submit")
    public ReadinessCategory submit(
            @PathVariable String sessionId,
            @RequestBody Question question,
            @RequestParam String answer
    ) {
        return orchestrator.submitAnswer(
                sessionId,
                question,
                answer
        );
    }
}
