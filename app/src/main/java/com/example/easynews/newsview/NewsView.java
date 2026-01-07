package com.example.easynews.newsview;

import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.easynews.MainActivity;
import com.example.easynews.R;
import com.example.easynews.homepage.HomePage;
import com.example.easynews.homepage.HomePageViewModel;
import com.google.android.material.button.MaterialButton;

public class NewsView extends Fragment {
    ImageView toHome, imageSrc;
    TextView titleTv, contentTv, dateTv;
    MaterialButton btnViewmore;
    String url;
    private HomePageViewModel viewModel;
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_news_view, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState){
        toHome = view.findViewById(R.id.newsToHome);
        viewModel = new ViewModelProvider(requireActivity()).get(HomePageViewModel.class);
        titleTv = view.findViewById(R.id.title);
        contentTv = view.findViewById(R.id.content);
        imageSrc = view.findViewById(R.id.image);
        dateTv = view.findViewById(R.id.date);
        btnViewmore = view.findViewById(R.id.viewmore);
        viewModel.getArticle().observe(getViewLifecycleOwner(), article -> {
            if (article != null) {
                titleTv.setText(article.getTitle());
                contentTv.setText(article.getContent());
                dateTv.setText(article.getPublishedAt());
                Glide.with(this)
                        .load(article.getUrlToImage())
                        .into(imageSrc);
                url = article.getUrl();
            }
        });
        btnViewmore.setOnClickListener(view1 -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });
        toHome.setOnClickListener(view3->{
            if (getActivity() instanceof MainActivity){
                ((MainActivity)getActivity()).load_fragment(new HomePage());
            }
        });
    }
}