package com.example.languagelearningapp.activities;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.R;
import com.example.languagelearningapp.adaptors.FlashcardAdapter;
import com.example.languagelearningapp.helpers.FirebaseHelper;
import com.example.languagelearningapp.models.Word;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Flash_card_activity extends AppCompatActivity {
    private RecyclerView rv;
    private FlashcardAdapter adapter;
    private List<Word> words = new ArrayList<>();
    private TextToSpeech tts;
    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_flashcard);
        rv = findViewById(R.id.rvFlashcards);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new FlashcardAdapter(words, txt -> speak(txt));
        rv.setAdapter(adapter);
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) tts.setLanguage(Locale.ENGLISH);
        });
        loadUserWords();
    }

    private void loadUserWords() {
        String uid = FirebaseHelper.uid();
        if (uid == null) return;
        CollectionReference col = FirebaseHelper.db().collection("users").document(uid).collection("words");
        col.get().addOnCompleteListener(t -> {
            if (t.isSuccessful()) {
                QuerySnapshot snap = t.getResult();
                words.clear();
                if (snap != null && !snap.isEmpty()) {
                    for (var ds : snap.getDocuments()) {
                        Word w = ds.toObject(Word.class);
                        if (w!=null) { w.setId(ds.getId()); words.add(w); }
                    }
                    adapter.notifyDataSetChanged();
                } else {
                    // seed sample words
                    col.add(new Word(null,"Hello","Hola"));
                    col.add(new Word(null,"Thank you","Gracias"))
                            .addOnCompleteListener(x -> loadUserWords());
                }
            } else {
                Toast.makeText(this,"Failed to load words", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void speak(String t) { if (tts!=null) tts.speak(t, TextToSpeech.QUEUE_FLUSH, null, "tts1"); }

    @Override protected void onDestroy() {
        if (tts!=null) { tts.stop(); tts.shutdown(); }
        super.onDestroy();
    }
}
