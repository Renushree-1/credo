package com.credo.eos.scoring;

import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class ScoringEngine {

    private final BenchmarkResolver benchmarkResolver;

    private static final Map<DimensionType, Double> WEIGHTS =
            Map.of(
                    DimensionType.COMMUNICATION, 0.30,
                    DimensionType.COGNITIVE, 0.25,
                    DimensionType.DOMAIN, 0.25,
                    DimensionType.PROFESSIONAL, 0.20
            );

    public ScoringEngine(BenchmarkResolver benchmarkResolver) {
        this.benchmarkResolver = benchmarkResolver;
    }

    public ReadinessCategory score(List<DimensionScore> scores) {

        double weightedScore = 0.0;

        for (DimensionScore ds : scores) {
            weightedScore +=
                    ds.getScore()
                    * WEIGHTS.getOrDefault(ds.getDimension(), 0.0);
        }

        return benchmarkResolver.resolve(weightedScore);
    }
}
