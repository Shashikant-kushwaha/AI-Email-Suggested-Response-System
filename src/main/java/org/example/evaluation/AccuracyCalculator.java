package org.example.evaluation;

import java.util.*;

public class AccuracyCalculator {

    public double calculateSimilarity(String expected,
                                      String generated) {

        Set<String> expectedWords = getWords(expected);

        Set<String> generatedWords = getWords(generated);

        Set<String> intersection =
                new HashSet<>(expectedWords);

        intersection.retainAll(generatedWords);

        Set<String> union =
                new HashSet<>(expectedWords);

        union.addAll(generatedWords);

        if (union.isEmpty()) {

            return 0;

        }

        return Math.round(
                (intersection.size() * 100.0)
                        / union.size()
        );

    }

    public double calculateKeywordCoverage(String expected,
                                           String generated) {

        Set<String> expectedWords =
                getWords(expected);

        Set<String> generatedWords =
                getWords(generated);

        int matched = 0;

        for (String word : expectedWords) {

            if (generatedWords.contains(word)) {

                matched++;

            }

        }

        return Math.round(
                matched * 100.0
                        / expectedWords.size()
        );

    }

    public double calculateLengthScore(String expected,
                                       String generated) {

        int expectedLength =
                expected.split("\\s+").length;

        int generatedLength =
                generated.split("\\s+").length;

        double ratio =
                (double) Math.min(expectedLength,
                        generatedLength)
                        /
                        Math.max(expectedLength,
                                generatedLength);

        return Math.round(ratio * 100);

    }

    private Set<String> getWords(String text) {

        return new HashSet<>(

                Arrays.asList(

                        text.toLowerCase()

                                .replaceAll("[^a-z ]", "")

                                .split("\\s+")

                )

        );

    }

}