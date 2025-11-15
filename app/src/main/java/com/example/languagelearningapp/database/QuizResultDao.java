package com.example.languagelearningapp.database;

public class QuizResultDao {
    private int score;
    private int total;
    private long timestamp;

    public QuizResultDao(){}

    public QuizResultDao(int score, int total, long timestamp) {
        this.score = score; this.total = total; this.timestamp = timestamp;
    }

    public int getScore(){ return score; }
    public int getTotal(){ return total; }
    public long getTimestamp(){ return timestamp; }
}
