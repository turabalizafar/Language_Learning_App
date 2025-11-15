package com.example.languagelearningapp.models;

public class QuizResult {
    private int score;
    private int total;
    private long timestamp;

    public QuizResult() {}
    public QuizResult(int score, int total, long timestamp) {
        this.score = score; this.total = total; this.timestamp = timestamp;
    }
    public int getScore(){ return score; }
    public int getTotal(){ return total; }
    public long getTimestamp(){ return timestamp; }
}
