package org.example.model;

public class EvaluationResult {

    private double similarityScore;
    private double keywordScore;
    private double lengthScore;
    private double overallScore;
    private String feedback;

    public EvaluationResult() {
    }

    public EvaluationResult(double similarityScore, double keywordScore,
                            double lengthScore, double overallScore,
                            String feedback) {
        this.similarityScore = similarityScore;
        this.keywordScore = keywordScore;
        this.lengthScore = lengthScore;
        this.overallScore = overallScore;
        this.feedback = feedback;
    }

    public double getSimilarityScore() {
        return similarityScore;
    }

    public void setSimilarityScore(double similarityScore) {
        this.similarityScore = similarityScore;
    }

    public double getKeywordScore() {
        return keywordScore;
    }

    public void setKeywordScore(double keywordScore) {
        this.keywordScore = keywordScore;
    }

    public double getLengthScore() {
        return lengthScore;
    }

    public void setLengthScore(double lengthScore) {
        this.lengthScore = lengthScore;
    }

    public double getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(double overallScore) {
        this.overallScore = overallScore;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    @Override
    public String toString() {
        return "EvaluationResult{" +
                "similarityScore=" + similarityScore +
                ", keywordScore=" + keywordScore +
                ", lengthScore=" + lengthScore +
                ", overallScore=" + overallScore +
                ", feedback='" + feedback + '\'' +
                '}';
    }
}