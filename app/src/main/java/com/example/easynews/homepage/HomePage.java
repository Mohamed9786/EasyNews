package com.example.easynews.homepage;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.example.easynews.MainActivity;
import com.example.easynews.R;
import com.example.easynews.common.Article;
import com.example.easynews.newsview.NewsView;
import com.example.easynews.profilepage.ProfilePage;
import com.google.android.material.divider.MaterialDividerItemDecoration;

public class HomePage extends Fragment implements RecyclerViewInterface{
    private ImageView btnProfile;
    private NewsAdapter adapter;
    private HomePageViewModel viewModel;
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home_page, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.newsList);

        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        recyclerView.setLayoutManager(layoutManager);
        MaterialDividerItemDecoration divider = new MaterialDividerItemDecoration(
                recyclerView.getContext(),
                layoutManager.getOrientation()
        );
        divider.setDividerColorResource(getContext(), R.color.grey); // Use your color resource
        divider.setDividerThickness(2); // Set thickness in pixels
        recyclerView.addItemDecoration(divider);
        adapter = new NewsAdapter(this);
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(HomePageViewModel.class);
        viewModel.getArticles().observe(getViewLifecycleOwner(), articles -> {
            if (articles != null){
                adapter.setArticles(articles);
            }
        });
        return view;
    }

    @Override
    public void onItemClick(int position){
        if (getActivity() instanceof MainActivity){
            Article clickedArticle = viewModel.getArticles().getValue().get(position);
            viewModel.selectArticle(clickedArticle);
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).load_fragment(new NewsView());
            }
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        btnProfile = view.findViewById(R.id.profileImage);
        btnProfile.setOnClickListener(view1 ->{
            if (getActivity() instanceof MainActivity){
                ((MainActivity)getActivity()).load_fragment(new ProfilePage());
            }
        });

    }

}