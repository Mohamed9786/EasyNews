package com.example.easynews;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.easynews.common.data.DataHandler;
import com.example.easynews.common.popup.PopUpMessage;
import com.example.easynews.common.popup.PopUpViewModel;
import com.example.easynews.loginpage.LoginPage;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.messaging.FirebaseMessaging;

import androidx.core.splashscreen.SplashScreen;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {
    private boolean isReady = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);
        splashScreen.setKeepOnScreenCondition(() -> !isReady);
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            isReady = true;
        }, 2000);

        super.onCreate(savedInstanceState);
        /*FirebaseMessaging.getInstance().getToken().addOnCompleteListener(task -> {
            Log.d("FCM_TOKEN", task.getResult());
        });*/
        /*FirebaseInstallations.getInstance().getId().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                String installationId = task.getResult();
                Log.d("FIAM_TEST", "Your Installation ID is: " + installationId);
            }
        });*/
        PopUpViewModel toastviewModel = new ViewModelProvider(this).get(PopUpViewModel.class);
        toastviewModel.getToastTrigger().observe(this, message -> {
            if (message != null) {
                PopUpMessage toast = new PopUpMessage();
                Bundle args = new Bundle();
                args.putString("msg", message);
                toast.setArguments(args);
                toast.show(getSupportFragmentManager(), "custom toast");
                toastviewModel.triggerToast(null);
            }
        });
        DataHandler.init(this);

        setContentView(R.layout.main_activity);
        if (savedInstanceState == null){
            load_authentication_fragment(new LoginPage());
        }

    }
    public void load_fragment(Fragment fragment){
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
    public void load_authentication_fragment(Fragment fragment){
        getSupportFragmentManager().popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}