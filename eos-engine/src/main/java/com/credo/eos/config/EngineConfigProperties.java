package com.credo.eos.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "engine")
public class EngineConfigProperties {

    private Assessment assessment;
    private Adaptive adaptive;
    private Proctoring proctoring;
    private Scoring scoring;

    public Assessment getAssessment() { return assessment; }
    public void setAssessment(Assessment assessment) { this.assessment = assessment; }

    public Adaptive getAdaptive() { return adaptive; }
    public void setAdaptive(Adaptive adaptive) { this.adaptive = adaptive; }

    public Proctoring getProctoring() { return proctoring; }
    public void setProctoring(Proctoring proctoring) { this.proctoring = proctoring; }

    public Scoring getScoring() { return scoring; }
    public void setScoring(Scoring scoring) { this.scoring = scoring; }

    // ===== Nested Classes =====

    public static class Assessment {
        private int minQuestions;
        private int maxQuestions;
        public int getMinQuestions() { return minQuestions; }
        public void setMinQuestions(int minQuestions) { this.minQuestions = minQuestions; }
        public int getMaxQuestions() { return maxQuestions; }
        public void setMaxQuestions(int maxQuestions) { this.maxQuestions = maxQuestions; }
    }

    public static class Adaptive {
        private Difficulty difficulty;
        public Difficulty getDifficulty() { return difficulty; }
        public void setDifficulty(Difficulty difficulty) { this.difficulty = difficulty; }

        public static class Difficulty {
            private double easyThreshold;
            private double mediumThreshold;
            private double hardThreshold;
            public double getEasyThreshold() { return easyThreshold; }
            public void setEasyThreshold(double easyThreshold) { this.easyThreshold = easyThreshold; }
            public double getMediumThreshold() { return mediumThreshold; }
            public void setMediumThreshold(double mediumThreshold) { this.mediumThreshold = mediumThreshold; }
            public double getHardThreshold() { return hardThreshold; }
            public void setHardThreshold(double hardThreshold) { this.hardThreshold = hardThreshold; }
        }
    }

    public static class Proctoring {
        private int maxViolations;
        public int getMaxViolations() { return maxViolations; }
        public void setMaxViolations(int maxViolations) { this.maxViolations = maxViolations; }
    }

    public static class Scoring {
        private Map<String, Double> weights;
        public Map<String, Double> getWeights() { return weights; }
        public void setWeights(Map<String, Double> weights) { this.weights = weights; }
    }
}
