package com.example.languagelearningapp.models;

import java.util.List;

public class Quiz_Question {
    private String question;
    private String correct;
    private List<String> options;

    public Quiz_Question() {}
    public Quiz_Question(String question, String correct, List<String> options) {
        this.question = question; this.correct = correct; this.options = options;
    }
    public String getQuestion() { return question; }
    public String getCorrect() { return correct; }
    public List<String> getOptions() { return options; }
    public void setQuestion(String q) { this.question = q; }
    public void setCorrect(String c) { this.correct = c; }
    public void setOptions(List<String> o) { this.options = o; }
}
