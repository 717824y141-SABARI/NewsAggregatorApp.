package com.news.aggregators;
import java.time.LocalDateTime;
public class Article {
    private String articleId;
    private String title;
    private String category;
    private Source publisher;
    private LocalDateTime publishTime;
    private static int articleCount = 0;  
    public Article(String title, String category, Source publisher, LocalDateTime publishTime) {
        articleCount++;
        this.articleId = "ART" + articleCount;
        this.title = title;
        this.category = category;
        this.publisher = publisher;
        this.publishTime = publishTime;
    }
    public String getArticleId() { return articleId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Source getPublisher() { return publisher; }
    public void setPublisher(Source publisher) { this.publisher = publisher; }   
    public LocalDateTime getPublishTime() { return publishTime; }
    public void setPublishTime(LocalDateTime publishTime) { this.publishTime = publishTime; }   
    @Override
    public String toString() {
        return "[" + publishTime.toLocalDate() + "] " + title + " (" + category + ") - " + publisher.getName();
    }
}

