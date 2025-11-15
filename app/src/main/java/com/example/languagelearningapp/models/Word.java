package com.example.languagelearningapp.models;

public class Word {
    private String id;
    private String word;
    private String translation;

    public Word() {}
    public Word(String id, String word, String translation) {
        this.id = id; this.word = word; this.translation = translation;
    }

    public String getId() { return id; }
    public String getWord() { return word; }
    public String getTranslation() { return translation; }
    public void setId(String id) { this.id = id; }
    public void setWord(String word) { this.word = word; }
    public void setTranslation(String translation) { this.translation = translation; }
}
