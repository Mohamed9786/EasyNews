package com.example.easynews.profilepage;
import androidx.lifecycle.ViewModel;

import com.example.easynews.common.data.DataHandler;
import com.google.firebase.auth.FirebaseAuth;

public class ProfilePageViewModel extends ViewModel {
    public void logoutAction(){
        FirebaseAuth.getInstance().signOut();
        DataHandler.clearAll();
    }
}