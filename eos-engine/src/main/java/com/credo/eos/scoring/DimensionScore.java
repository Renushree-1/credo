package com.credo.eos.scoring;

public class DimensionScore {

    private final DimensionType dimension;
    private final double score;
    private final String remark;

    public DimensionScore(
            DimensionType dimension,
            double score,
            String remark
    ) {
        this.dimension = dimension;
        this.score = score;
        this.remark = remark;
    }

    public DimensionType getDimension() {
        return dimension;
    }

    public double getScore() {
        return score;
    }

    public String getRemark() {
        return remark;
    }
}
