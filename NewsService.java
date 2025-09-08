package com.news.aggregators;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NewsService {
    private List<Source> sources;
    private List<Article> articles;
    
    public NewsService() {
        sources = new ArrayList<>();
        articles = new ArrayList<>();
    }
    
    public void addSource(Source s) {
        sources.add(s);
    }
    
    public List<Source> getSources() {
        return sources;
    }
    
    public List<Article> getArticles() {
        return articles;
    }
    
    
    public void fetch() {
        articles.clear();
        Random rnd = new Random();
        int count = 20;
        for (int i = 0; i < count; i++) {
            Source s = sources.get(rnd.nextInt(sources.size()));
            String title = "Breaking news " + (i + 1) + " from " + s.getName();
            LocalDateTime time = LocalDateTime.now().minusHours(rnd.nextInt(48));
            Article a = new Article(title, s.getCategory(), s, time);
            articles.add(a);
        }
    }
    
    
    public List<Article> filter(String category) {
        List<Article> filtered = new ArrayList<>();
        for (Article a : articles) {
            if (a.getCategory().equalsIgnoreCase(category)) {
                filtered.add(a);
            }
        }
        return filtered;
    }
    
    
    public List<Article> filter(LocalDateTime from, LocalDateTime to) {
        List<Article> filtered = new ArrayList<>();
        for (Article a : articles) {
            if ((a.getPublishTime().isEqual(from) || a.getPublishTime().isAfter(from)) &&
                (a.getPublishTime().isEqual(to) || a.getPublishTime().isBefore(to))) {
                filtered.add(a);
            }
        }
        return filtered;
    }
    
    
    public List<Article> filterByKeyword(String keyword) {
        List<Article> filtered = new ArrayList<>();
        for (Article a : articles) {
            if (a.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                filtered.add(a);
            }
        }
        return filtered;
    }
    
    public String trustReport() {
        StringBuilder sb = new StringBuilder("Source Trust Scores:\n");
        for (Source s : sources) {
            sb.append(s.getName()).append(": ").append(String.format("%.2f", s.getTrustScore())).append("\n");
        }
        return sb.toString();
    }
}

