package com.example.languagelearningapp.helpers;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPrefManager {
    private static final String PREFS = "lang_prefs";
    private static final String KEY_LANG = "selected_lang";

    public static void saveLanguage(Context ctx, String code) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        sp.edit().putString(KEY_LANG, code).apply();
    }

    public static String getLanguage(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getString(KEY_LANG, null);
    }

    public static void clearAll(Context ctx){
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        sp.edit().clear().apply();
    }

}
