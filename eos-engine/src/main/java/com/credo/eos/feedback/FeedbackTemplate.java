package com.credo.eos.feedback;

import com.credo.eos.scoring.DimensionType;

public class FeedbackTemplate {

    public static String positive(DimensionType dimension) {
        return "Strong performance in " + dimension + ".";
    }

    public static String improvement(DimensionType dimension) {
        return "Needs improvement in " + dimension + ".";
    }
}
