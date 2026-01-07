package com.example.easynews.loginpage;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.easynews.common.data.DataHandler;
import com.example.easynews.common.popup.PopUpMessage;
import com.example.easynews.common.popup.PopUpViewModel;
import com.example.easynews.homepage.HomePage;
import com.example.easynews.signuppage.SignupPage;
import com.example.easynews.MainActivity;
import com.example.easynews.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class LoginPage extends Fragment {
    private TextInputEditText emailField, passwordField;
    private MaterialButton loginBtn;
    private TextView registerBtn;
    private LoginPageViewModel viewModel;
    private PopUpViewModel toast;
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login_page, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        toast = new ViewModelProvider(requireActivity()).get(PopUpViewModel.class);
        viewModel = new ViewModelProvider(this).get(LoginPageViewModel.class);

        if(DataHandler.getSession("isLoggedIn", false)){
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).load_authentication_fragment(new HomePage());
            }
        }
        emailField = view.findViewById(R.id.loginemail);
        passwordField = view.findViewById(R.id.loginpassword);
        loginBtn = view.findViewById(R.id.btnLogin);
        registerBtn = view.findViewById(R.id.btnRegister);

        loginBtn.setOnClickListener(v -> {
            String email = emailField.getText().toString().trim();
            String password = passwordField.getText().toString().trim();
            viewModel.loginUser(email, password);
        });

        registerBtn.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).load_authentication_fragment(new SignupPage());
            }
        });

        viewModel.getLoginStatus().observe(getViewLifecycleOwner(), message -> {
            //Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
            toast.triggerToast(message);
        });

        viewModel.getLoginSuccess().observe(getViewLifecycleOwner(), success -> {
            if (success && getActivity() instanceof MainActivity) {
                DataHandler.getData();
                ((MainActivity) getActivity()).load_authentication_fragment(new HomePage());
            }
        });
    }
}