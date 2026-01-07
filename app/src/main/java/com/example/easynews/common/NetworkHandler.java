package com.example.easynews.common;

import com.example.easynews.BuildConfig;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class NetworkHandler {
    public interface NewsResponseListener {
        void onSuccess(List<Article> articles);
        void onError(String message);
    }
    List<Article> articleList = new ArrayList<>();
    public void fetch(NewsResponseListener listener) {
        new Thread(() -> {
            try {
                String apiKey = BuildConfig.API_KEY;
                String baseUrl = BuildConfig.BASE_URL;
                String api = baseUrl+"/everything?q=software-engineering&apiKey="+apiKey;
                URL url = new URL(api);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestProperty("User-Agent", "Mozilla/5.0");
                connection.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                StringBuilder fullResponse = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    fullResponse.append(line);
                }
                reader.close();
                fetchData(listener, fullResponse);
            } catch (Exception e) {
                listener.onError(e.getMessage());
            }
        }).start();
    }
    public void fetchData(NewsResponseListener listener, StringBuilder fullResponse){
            try{
            JSONObject root = new JSONObject(fullResponse.toString());
            JSONArray articlesArray = root.getJSONArray("articles");

            for (int i = 0; i < articlesArray.length(); i++) {
                JSONObject articleJson = articlesArray.getJSONObject(i);

                articleList.add(new Article(
                        articleJson.optString("title", ""),
                        articleJson.optString("urlToImage", ""),
                        articleJson.optString("url", ""),
                        articleJson.optString("content", ""),
                        articleJson.optString("publishedAt", "")
                ));
            }
                listener.onSuccess(articleList);
            }
            catch (Exception e){
                listener.onError(e.getMessage());
            }
    }
}