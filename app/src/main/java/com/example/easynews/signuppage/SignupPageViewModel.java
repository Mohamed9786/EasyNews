package com.example.easynews.signuppage;

import androidx.lifecycle.ViewModel;

import com.example.easynews.common.data.DataHandler;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.LiveData;
import com.example.easynews.loginpage.model.User;
public class SignupPageViewModel extends ViewModel {
    private FirebaseAuth auth = FirebaseAuth.getInstance();
    private MutableLiveData<String> signupStatus = new MutableLiveData<>();
    public LiveData<String> getSignupStatus() {
        return signupStatus;
    }
    private MutableLiveData<Boolean> signupSuccess = new MutableLiveData<Boolean>();
    public LiveData<Boolean> getSignupSuccess() {
        return signupSuccess;
    }
    public void registerUser(String email, String password, String name){
        if (email.isEmpty() || password.isEmpty()){
            signupStatus.setValue("Please enter crendentials");
            return;
        }
        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                   if (task.isSuccessful()){
                       String uid = auth.getCurrentUser().getUid();
                       FirebaseFirestore db = FirebaseFirestore.getInstance();

                       User user = new User(name, email, password);
                       db.collection("users").document(uid).set(user);
                       signupSuccess.setValue(true);
                       DataHandler.saveSession("isLoggedIn", true);
                       DataHandler.getData();
                   }
                   else{
                       signupStatus.setValue("Error:" + task.getException().getMessage());
                   }
                });
    }
}