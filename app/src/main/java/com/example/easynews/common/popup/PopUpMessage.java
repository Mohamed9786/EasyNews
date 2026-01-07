package com.example.easynews.common.popup;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.example.easynews.R;
import com.google.android.material.button.MaterialButton;

public class PopUpMessage extends DialogFragment {

    public PopUpMessage(){

    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v =  inflater.inflate(R.layout.fragment_pop_up_message, container, false);
        TextView text = v.findViewById(R.id.toast);
        MaterialButton btn = v.findViewById(R.id.btnOkay);
        text.setText(getArguments().getString("msg"));

        btn.setOnClickListener(view ->{dismiss();});
        //new Handler(Looper.getMainLooper()).postDelayed(this::dismiss, 2500);
        return v;
    }
    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            Window window = getDialog().getWindow();
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setDimAmount(0.3f);
            window.setFlags(WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE);

            WindowManager.LayoutParams params = window.getAttributes();
            params.gravity = Gravity.CENTER;
            params.y = 100;
            window.setAttributes(params);
        }
    }

}