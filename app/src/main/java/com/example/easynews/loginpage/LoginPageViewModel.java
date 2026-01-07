package com.example.easynews.loginpage;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.easynews.common.data.DataHandler;
import com.google.firebase.auth.FirebaseAuth;

public class LoginPageViewModel extends ViewModel {
    private FirebaseAuth auth = FirebaseAuth.getInstance();
    private final MutableLiveData<String> loginStatus = new MutableLiveData<>();
    public LiveData<String> getLoginStatus() { return loginStatus; }
    private final MutableLiveData<Boolean> loginSuccess = new MutableLiveData<>();
    public LiveData<Boolean> getLoginSuccess() { return loginSuccess; }

    public void loginUser(String email, String password) {
        if (email.isEmpty() || password.isEmpty()) {
            loginStatus.setValue("Please enter credentials");
            return;
        }

        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        loginSuccess.setValue(true);
                        DataHandler.saveSession("isLoggedIn", true);
                    } else {
                        loginStatus.setValue("Login failed: " + task.getException().getMessage());
                    }
                });

    }
}