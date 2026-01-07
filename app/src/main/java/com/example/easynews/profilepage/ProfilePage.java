package com.example.easynews.profilepage;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import com.example.easynews.common.data.DataHandler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.easynews.MainActivity;
import com.example.easynews.R;
import com.example.easynews.homepage.HomePage;
import com.example.easynews.loginpage.LoginPage;
import com.google.android.material.button.MaterialButton;

public class ProfilePage extends Fragment {
    private ImageView profileToHome;
    public ProfilePageViewModel profilePageViewModel;
    private TextView nameProfile, emailProfile;
    private MaterialButton btnLogout;
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile_page, container, false);
    }
    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        nameProfile = view.findViewById(R.id.nameDisplay);
        emailProfile = view.findViewById(R.id.emailDisplay);
        profileToHome = view.findViewById(R.id.backToHome);
        btnLogout = view.findViewById(R.id.btnLogout);
        profilePageViewModel = new ViewModelProvider(requireActivity()).get(ProfilePageViewModel.class);

        nameProfile.setText(DataHandler.getUsername("name", "Guest"));
        emailProfile.setText(DataHandler.getEmail("email", "guest@gmail.com"));

        profileToHome.setOnClickListener(view1 -> {
            if (getActivity() instanceof MainActivity){
                ((MainActivity)getActivity()).load_fragment(new HomePage());
            }
        });
        btnLogout.setOnClickListener(view1 -> {
            profilePageViewModel.logoutAction();
            if (getActivity() instanceof MainActivity){
                ((MainActivity)getActivity()).load_authentication_fragment(new LoginPage());
            }
        });

    }

}