package com.example.languagelearningapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.languagelearningapp.helpers.FirebaseHelper;
import com.example.languagelearningapp.helpers.SharedPrefManager;
import com.example.languagelearningapp.R;
import com.google.firebase.auth.FirebaseUser;

public class Splash_activity extends AppCompatActivity {
    private static final long DELAY = 1500L;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        // Check user auth status
        new Handler().postDelayed(() -> {
            FirebaseUser u = FirebaseHelper.user();
            if (u == null) {
                // not logged in: go to Login
                startActivity(new Intent(this, LoginActivity.class));
                finish();
            } else {
                // user logged in: check language
                String lang = SharedPrefManager.getLanguage(this);
                if (lang == null) startActivity(new Intent(this, Language_Selection_Activity.class));
                else startActivity(new Intent(this, MainActivity.class));
                finish();
            }
        }, DELAY);
    }
}
