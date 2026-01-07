package com.example.easynews.homepage;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.easynews.common.NetworkHandler;
import com.example.easynews.common.Article;
import java.util.List;

public class HomePageViewModel extends ViewModel {
    private NetworkHandler handler = new NetworkHandler();
    public HomePageViewModel() {
        fetchNews();
    }
    private MutableLiveData<List<Article>> articles = new MutableLiveData<>();
    private MutableLiveData<Article> selectedArticle = new MutableLiveData<>();
    public LiveData<List<Article>> getArticles() {
        return articles;
    }
    public void selectArticle(Article article) {
        selectedArticle.setValue(article);
    }

    public MutableLiveData<Article> getArticle() {
        return selectedArticle;
    }

    public void fetchNews() {
        handler.fetch(new NetworkHandler.NewsResponseListener() {
            @Override
            public void onSuccess(List<com.example.easynews.common.Article> articlesList) {
                articles.postValue(articlesList);
            }

            @Override
            public void onError(String message) {
                Log.e("Error", message);
            }
        });
    }
}