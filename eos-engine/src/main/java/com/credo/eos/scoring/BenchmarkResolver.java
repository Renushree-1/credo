package com.credo.eos.scoring;

import org.springframework.stereotype.Component;

@Component
public class BenchmarkResolver {

    public ReadinessCategory resolve(double weightedScore) {

        if (weightedScore >= 8.5) {
            return ReadinessCategory.INDUSTRY_READY;
        }
        if (weightedScore >= 7.0) {
            return ReadinessCategory.ADVANCED;
        }
        if (weightedScore >= 5.5) {
            return ReadinessCategory.INTERMEDIATE;
        }
        if (weightedScore >= 4.0) {
            return ReadinessCategory.BASIC;
        }
        return ReadinessCategory.NOT_READY;
    }
}
