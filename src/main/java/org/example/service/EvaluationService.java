package org.example.service;

import org.example.evaluation.AccuracyCalculator;
import org.example.model.EvaluationResult;

public class EvaluationService {

    private final AccuracyCalculator calculator =
            new AccuracyCalculator();

    public EvaluationResult evaluate(String expectedReply,
                                     String generatedReply) {

        double similarity =
                calculator.calculateSimilarity(expectedReply,
                        generatedReply);

        double keyword =
                calculator.calculateKeywordCoverage(expectedReply,
                        generatedReply);

        double length =
                calculator.calculateLengthScore(expectedReply,
                        generatedReply);

        double overall =
                (similarity * 0.4)
                        + (keyword * 0.3)
                        + (length * 0.3);

        String feedback;

        if (overall >= 90) {

            feedback = "Excellent Response";

        } else if (overall >= 75) {

            feedback = "Good Response";

        } else {

            feedback = "Needs Improvements";

        }

        return new EvaluationResult(
                similarity,
                keyword,
                length,
                overall,
                feedback
        );

    }

}