package org.example.service;

import org.example.model.EmailPair;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RetrievalService {

    public EmailPair findBestMatch(String incomingEmail,
                                   List<EmailPair> dataset) {

        EmailPair bestMatch = null;

        double highestScore = 0;

        for (EmailPair pair : dataset) {

            double score = calculateSimilarity(
                    incomingEmail,
                    pair.getEmail()
            );

            if (score > highestScore) {

                highestScore = score;

                bestMatch = pair;

            }

        }

        return bestMatch;

    }

    private double calculateSimilarity(String text1,
                                       String text2) {

        Set<String> words1 =
                new HashSet<>(
                        List.of(
                                text1
                                        .toLowerCase()
                                        .replaceAll("[^a-z ]", "")
                                        .split("\\s+")
                        )
                );

        Set<String> words2 =
                new HashSet<>(
                        List.of(
                                text2
                                        .toLowerCase()
                                        .replaceAll("[^a-z ]", "")
                                        .split("\\s+")
                        )
                );

        Set<String> intersection =
                new HashSet<>(words1);

        intersection.retainAll(words2);

        Set<String> union =
                new HashSet<>(words1);

        union.addAll(words2);

        if (union.isEmpty()) {

            return 0;

        }

        return (double) intersection.size()
                / union.size();

    }

}