package com.example.easynews.signuppage;

import androidx.lifecycle.ViewModelProvider;

import com.example.easynews.MainActivity;
import com.example.easynews.common.popup.PopUpMessage;
import com.example.easynews.common.popup.PopUpViewModel;
import com.example.easynews.homepage.HomePage;
import com.example.easynews.loginpage.LoginPage;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.example.easynews.R;

public class SignupPage extends Fragment {
    private TextInputEditText emailSignup, passwordSignup, nameSignup;
    private MaterialButton btnSignup;
    private TextView btnLogin;
    private SignupPageViewModel viewModel = new SignupPageViewModel();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_signup_page, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(SignupPageViewModel.class);
        PopUpViewModel toast = new ViewModelProvider(requireActivity()).get(PopUpViewModel.class);
        emailSignup = view.findViewById(R.id.email);
        passwordSignup = view.findViewById(R.id.password);
        nameSignup = view.findViewById(R.id.username);
        btnSignup = view.findViewById(R.id.signup);
        btnLogin = view.findViewById(R.id.btnGoLogin);

        btnSignup.setOnClickListener(v -> {
            String email = emailSignup.getText().toString().trim();
            String pass = passwordSignup.getText().toString().trim();
            String name = nameSignup.getText().toString();
            viewModel.registerUser(email, pass, name);
        });

        btnLogin.setOnClickListener(view1 ->{
            if(getActivity() instanceof MainActivity){
                ((MainActivity)getActivity()).load_authentication_fragment(new LoginPage());
            }
        });
        viewModel.getSignupStatus().observe(getViewLifecycleOwner(), message->{
            //Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
            toast.triggerToast(message);
        });

        viewModel.getSignupSuccess().observe(getViewLifecycleOwner(), success ->{
            if(getActivity() instanceof MainActivity){
                ((MainActivity)getActivity()).load_authentication_fragment(new HomePage());
            }
        });
    }

}