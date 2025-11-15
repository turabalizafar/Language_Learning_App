package com.example.languagelearningapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.example.languagelearningapp.R;
import com.example.languagelearningapp.helpers.SharedPrefManager;

public class Language_Selection_Activity extends AppCompatActivity {
    private RadioGroup rg;
    private Button btnContinue;
    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.language_selection_activity);
        rg = findViewById(R.id.rgLanguages);
        btnContinue = findViewById(R.id.btnContinueLang);
        btnContinue.setOnClickListener(v -> {
            int id = rg.getCheckedRadioButtonId();
            RadioButton rb = findViewById(id);
            String code = "en";
            if (rb != null) {
                String t = rb.getText().toString().toLowerCase();
                if (t.contains("spanish")) code = "es";
                else if (t.contains("french")) code = "fr";
            }
            SharedPrefManager.saveLanguage(this, code);
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
