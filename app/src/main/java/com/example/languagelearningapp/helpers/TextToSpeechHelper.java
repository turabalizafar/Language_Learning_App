package com.example.languagelearningapp.helpers;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import java.util.Locale;

public class TextToSpeechHelper implements TextToSpeech.OnInitListener {
    private TextToSpeech tts;
    private Locale locale = Locale.ENGLISH;

    public TextToSpeechHelper(Context ctx) {
        tts = new TextToSpeech(ctx, this);
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
        if (tts != null) tts.setLanguage(locale);
    }

    public void speak(String text) {
        if (tts != null) tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "tts1");
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS && tts != null) tts.setLanguage(locale);
    }

    public void shutdown(){
        if (tts != null){ tts.stop(); tts.shutdown(); tts = null; }
    }
}
