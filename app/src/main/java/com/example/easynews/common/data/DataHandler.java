package com.example.easynews.common.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class DataHandler {
    private static final String PREF_NAME = "UserData";
    private static SharedPreferences sharedPreference;
    private static SharedPreferences.Editor editor;

    public static void init(Context context){
        if (sharedPreference == null){
            sharedPreference = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            editor = sharedPreference.edit();
        }
    }
    public static void saveEmail(String key, String value){
        editor.putString(key, value);
        editor.apply();
    }
    public static String getEmail(String key, String defaultValue){
        return sharedPreference.getString(key, defaultValue);
    }

    public static void saveSession(String key, Boolean value){
        editor.putBoolean(key, value);
        editor.apply();
    }
    public static Boolean getSession(String key, Boolean defaultValue){
        return sharedPreference.getBoolean(key, defaultValue);
    }
    public static void saveUsername(String key, String value){
        editor.putString(key, value);
        editor.apply();
    }
    public static String getUsername(String key, String defaultValue){
        return sharedPreference.getString(key, defaultValue);
    }
    public static void clearAll(){
        if (editor != null){
            editor.clear();
            editor.apply();
        }
    }
    public static void getData(){
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        DocumentReference docRef = FirebaseFirestore.getInstance().collection("users").document(uid);

        docRef.get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                DocumentSnapshot documentSnapshot = task.getResult();
                if (documentSnapshot.exists()) {
                    String name = documentSnapshot.getString("name");
                    String email = documentSnapshot.getString("email");
                    DataHandler.saveEmail("email", email);
                    DataHandler.saveUsername("name", name);
                }
            }
        });
    }
}
