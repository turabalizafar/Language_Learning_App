package com.example.languagelearningapp.helpers;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class FirebaseHelper {
    private static final FirebaseAuth auth = FirebaseAuth.getInstance();
    private static final FirebaseFirestore firestore = FirebaseFirestore.getInstance();

    public static FirebaseAuth auth() { return auth; }
    public static FirebaseUser user() { return auth.getCurrentUser(); }
    public static FirebaseFirestore db() { return firestore; }
    public static String uid() {
        FirebaseUser u = user();
        return (u != null) ? u.getUid() : null;
    }
}
