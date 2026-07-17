package org.example;

import org.example.model.EmailPair;
import org.example.model.EvaluationResult;
import org.example.service.*;
import org.example.util.OutputWriter;
import java.util.HashMap;
import java.util.Map;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Load Dataset classes
        DatasetService datasetService = new DatasetService();
        List<EmailPair> dataset = datasetService.loadEmails();

        // Incoming Email
        String incomingEmail = "Hi Team, I forgot my account password. Please help.";

        // Find Similar Email
        RetrievalService retrievalService = new RetrievalService();
        EmailPair matchedEmail =
                retrievalService.findBestMatch(incomingEmail, dataset);

        // Generate Suggested Reply
        AIService aiService = new AIService();
        String generatedReply =
                aiService.generateReply(incomingEmail, matchedEmail);

        // Evaluate Reply
        EvaluationService evaluationService =
                new EvaluationService();

        EvaluationResult result =
                evaluationService.evaluate(
                        matchedEmail.getReply(),
                        generatedReply
                );

        // Output
        System.out.println("----------------------------------");
        System.out.println("Incoming Email");
        System.out.println("----------------------------------");
        System.out.println(incomingEmail);

        System.out.println("\n----------------------------------");
        System.out.println("Best Matching Email");
        System.out.println("----------------------------------");
        System.out.println(matchedEmail.getEmail());

        System.out.println("\n----------------------------------");
        System.out.println("Expected Reply");
        System.out.println("----------------------------------");
        System.out.println(matchedEmail.getReply());

        System.out.println("\n----------------------------------");
        System.out.println("Generated Reply");
        System.out.println("----------------------------------");
        System.out.println(generatedReply);

        System.out.println("\n----------------------------------");
        System.out.println("Evaluation");
        System.out.println("----------------------------------");

        System.out.println(result);

        LLMEvaluationService judge =
                new LLMEvaluationService();

        String aiEvaluation =
                judge.evaluate(
                        matchedEmail.getReply(),
                        generatedReply);

        System.out.println();

        System.out.println("----------------------------------");
        System.out.println("LLM Evaluation");
        System.out.println("----------------------------------");

        System.out.println(aiEvaluation);

        Map<String, Object> report = new HashMap<>();

        report.put("incomingEmail", incomingEmail);
        report.put("matchedEmail", matchedEmail.getEmail());
        report.put("expectedReply", matchedEmail.getReply());
        report.put("generatedReply", generatedReply);
        report.put("overallScore", result.getOverallScore());
        report.put("feedback", result.getFeedback());

        OutputWriter.save(report);

    }

}