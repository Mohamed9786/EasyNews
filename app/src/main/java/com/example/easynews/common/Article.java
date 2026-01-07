package com.example.easynews.common;

public class Article {
    private final String content;
    private String title;
    private String urlToImage;
    private String url;
    private String publishedAt;

    public Article(String title, String urlToImage, String url, String content, String publishedAt) {
        this.title = title;
        this.urlToImage = urlToImage;
        this.url = url;
        this.content = content;
        this.publishedAt = publishedAt;
    }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getUrlToImage() { return urlToImage; }
    public String getPublishedAt(){ return publishedAt; }
    public String getUrl(){ return url; }
}