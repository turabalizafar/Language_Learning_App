package com.example.languagelearningapp.activities;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.languagelearningapp.R;
import com.example.languagelearningapp.helpers.FirebaseHelper;
import com.example.languagelearningapp.models.QuizResult;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.concurrent.atomic.AtomicInteger;

public class Progress extends AppCompatActivity {
    private TextView tvTotalWords, tvQuizzesTaken, tvBestScore;
    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_progress);
        tvTotalWords = findViewById(R.id.tvTotalWords);
        tvQuizzesTaken = findViewById(R.id.tvQuizzesTaken);
        tvBestScore = findViewById(R.id.tvBestScore);
        loadProgress();
    }

    private void loadProgress() {
        String uid = FirebaseHelper.uid();
        if (uid == null) return;
        FirebaseHelper.db().collection("users").document(uid).collection("words").get()
                .addOnSuccessListener(snap -> tvTotalWords.setText("Words Learned: " + snap.size()))
                .addOnFailureListener(e -> Toast.makeText(this,"Failed to load words", Toast.LENGTH_SHORT).show());

        FirebaseHelper.db().collection("users").document(uid).collection("quizResults").get()
                .addOnSuccessListener((QuerySnapshot snap) -> {
                    tvQuizzesTaken.setText("Quizzes Taken: " + snap.size());
                    int best = 0;
                    for (var d: snap.getDocuments()){
                        QuizResult r = d.toObject(QuizResult.class);
                        if (r!=null && r.getScore() > best) best = r.getScore();
                    }
                    tvBestScore.setText("Best Score: " + best);
                })
                .addOnFailureListener(e -> Toast.makeText(this,"Failed to load quizzes", Toast.LENGTH_SHORT).show());
    }
}
