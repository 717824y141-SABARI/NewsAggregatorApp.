package com.news.aggregators;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NewsAppMain {
    public static void main(String[] args) {
        NewsService newsService = new NewsService();
        
       
        newsService.addSource(new Source("TechCrunch", "Tech", 9.2));
        newsService.addSource(new Source("ESPN", "Sports", 8.7));
        newsService.addSource(new Source("The Verge", "Tech", 8.9));
        newsService.addSource(new Source("Sky Sports", "Sports", 7.8));
        
        
        List<Subscriber> subscribers = new ArrayList<>();
        subscribers.add(new PaidSubscriber(1, "Alice", "alice@example.com", Arrays.asList("Tech", "Sports")));
        subscribers.add(new FreeSubscriber(2, "Bob", "bob@example.com", Arrays.asList("Tech")));
        subscribers.add(new PaidSubscriber(3, "Charlie", "charlie@example.com", Arrays.asList("Sports")));
        subscribers.add(new FreeSubscriber(4, "Diana", "diana@example.com", Arrays.asList("Sports", "Tech")));
        
        
        newsService.fetch();
        
       
        System.out.println("All Articles Fetched:\n");
        for (Article a : newsService.getArticles()) {
            System.out.println(a);
        }
        
        System.out.println("\n----- User Digests -----\n");
        for (Subscriber s : subscribers) {
            System.out.println(s.buildDigest(newsService.getArticles()));
            System.out.println("-------------------------");
        }
        
        System.out.println("\n----- Source Trust Report -----\n");
        System.out.println(newsService.trustReport());
        
        
        System.out.println("Filtered Tech Articles:");
        List<Article> techArticles = newsService.filter("Tech");
        techArticles.forEach(System.out::println);
        
        System.out.println("\nFiltered Articles from last 24 hours:");
        List<Article> recent = newsService.filter(LocalDateTime.now().minusHours(24), LocalDateTime.now());
        recent.forEach(System.out::println);
        
        System.out.println("\nFiltered Articles with keyword '1':");
        List<Article> keywordFiltered = newsService.filterByKeyword("1");
        keywordFiltered.forEach(System.out::println);
    }
}

