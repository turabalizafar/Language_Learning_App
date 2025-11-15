package com.example.languagelearningapp.activities;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.R;
import com.example.languagelearningapp.adaptors.QuizAdapter;
import com.example.languagelearningapp.helpers.FirebaseHelper;
import com.example.languagelearningapp.models.QuizResult;
import com.example.languagelearningapp.models.Word;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Quiz_activity extends AppCompatActivity implements QuizAdapter.OptionSelectListener {
    private TextView tvQuestion;
    private RecyclerView rvOptions;
    private Button btnNext;
    private List<String> currentOptions = new ArrayList<>();
    private QuizAdapter adapter;
    private List<Word> words = new ArrayList<>();
    private int currentIndex = 0;
    private int score = 0;
    private String selectedOption = null;
    private List<Word> shuffled = new ArrayList<>();

    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_quiz);
        tvQuestion = findViewById(R.id.tvQuestion);
        rvOptions = findViewById(R.id.rvOptions);
        btnNext = findViewById(R.id.btnNext);
        rvOptions.setLayoutManager(new LinearLayoutManager(this));
        adapter = new QuizAdapter(currentOptions, option -> selectedOption = option);
        rvOptions.setAdapter(adapter);
        btnNext.setOnClickListener(v -> onNext());
        loadWords();
    }

    private void onNext() {
        if (selectedOption == null) { Toast.makeText(this,"Select option", Toast.LENGTH_SHORT).show(); return; }
        Word correct = shuffled.get(currentIndex);
        if (selectedOption.equals(correct.getTranslation())) score++;
        currentIndex++;
        selectedOption = null;
        if (currentIndex >= shuffled.size() || currentIndex >= 5) {
            showResult();
        } else showQuestion();
    }

    private void loadWords() {
        String uid = FirebaseHelper.uid();
        if (uid == null) return;
        CollectionReference col = FirebaseHelper.db().collection("users").document(uid).collection("words");
        col.get().addOnCompleteListener(t -> {
            if (t.isSuccessful()) {
                QuerySnapshot snap = t.getResult();
                if (snap != null && !snap.isEmpty()) {
                    words.clear();
                    for (var ds: snap.getDocuments()) {
                        Word w = ds.toObject(Word.class);
                        if (w!=null) words.add(w);
                    }
                } else {
                    words.add(new Word(null,"Hello","Hola"));
                    words.add(new Word(null,"Thank you","Gracias"));
                }
                startQuizFromWords();
            } else {
                Toast.makeText(this,"Failed to load words", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startQuizFromWords() {
        Collections.shuffle(words);
        shuffled.clear();
        shuffled.addAll(words);
        if (shuffled.size() > 5) {
            shuffled = shuffled.subList(0,5);
        }
        currentIndex = 0; score = 0;
        showQuestion();
    }

    private void showQuestion() {
        Word w = shuffled.get(currentIndex);
        tvQuestion.setText(w.getWord());
        // prepare options
        List<String> opts = new ArrayList<>();
        opts.add(w.getTranslation());
        Random r = new Random();
        while (opts.size() < 4) {
            Word pick = words.get(r.nextInt(words.size()));
            if (!opts.contains(pick.getTranslation())) opts.add(pick.getTranslation());
        }
        Collections.shuffle(opts);
        currentOptions.clear();
        currentOptions.addAll(opts);
        adapter.setOptions(currentOptions);
    }

    private void showResult() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        View v = getLayoutInflater().inflate(R.layout.dialog_score, null);
        TextView tvScore = v.findViewById(R.id.tvScore);
        Button btnClose = v.findViewById(R.id.btnCloseScore);
        tvScore.setText(score + " / " + shuffled.size());
        b.setView(v);
        AlertDialog d = b.create();
        btnClose.setOnClickListener(x -> d.dismiss());
        d.show();

        // save
        String uid = FirebaseHelper.uid();
        if (uid != null) {
            FirebaseHelper.db().collection("users").document(uid).collection("quizResults")
                    .add(new QuizResult(score, shuffled.size(), System.currentTimeMillis()));
        }
    }

    @Override
    public void onOptionSelected(String option) {
        selectedOption = option;
    }
}
