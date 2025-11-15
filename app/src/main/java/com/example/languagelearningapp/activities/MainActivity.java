package com.example.languagelearningapp.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.example.languagelearningapp.R;

public class MainActivity extends AppCompatActivity {
    private CardView cardVocabulary, cardGrammar, cardFlashcards, cardQuiz;

    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_main);
        cardVocabulary = findViewById(R.id.cardVocabulary);
        cardGrammar = findViewById(R.id.cardGrammar);
        cardFlashcards = findViewById(R.id.cardFlashcards);
        cardQuiz = findViewById(R.id.cardQuiz);

        cardVocabulary.setOnClickListener(v -> startActivity(new Intent(this, Flash_card_activity.class)));
        cardGrammar.setOnClickListener(v -> startActivity(new Intent(this, Flash_card_activity.class)));
        cardFlashcards.setOnClickListener(v -> startActivity(new Intent(this, Flash_card_activity.class)));
        cardQuiz.setOnClickListener(v -> startActivity(new Intent(this, Quiz_activity.class)));
    }
}
