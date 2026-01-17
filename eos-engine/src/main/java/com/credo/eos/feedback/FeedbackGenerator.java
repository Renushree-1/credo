package com.credo.eos.feedback;

import com.credo.eos.scoring.DimensionScore;
import com.credo.eos.scoring.ReadinessCategory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FeedbackGenerator {

    public String generate(
            List<DimensionScore> scores,
            ReadinessCategory category
    ) {
        String dimensionFeedback = scores.stream()
                .map(ds ->
                        ds.getScore() >= 6
                                ? FeedbackTemplate.positive(ds.getDimension())
                                : FeedbackTemplate.improvement(ds.getDimension())
                )
                .collect(Collectors.joining(" "));

        return "Overall Readiness: " + category +
                ". " + dimensionFeedback;
    }
}
