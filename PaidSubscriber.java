package com.news.aggregators;

import java.util.List;

public class PaidSubscriber extends Subscriber {
    private int maxArticles;
    private boolean premiumSupport;
    
    public PaidSubscriber(int id, String name, String email, List<String> preferences) {
        super(id, name, email, preferences, "Paid");
        this.maxArticles = 10;
        this.premiumSupport = true;
    }
    
    public int getMaxArticles() { return maxArticles; }
    public void setMaxArticles(int maxArticles) { this.maxArticles = maxArticles; }
    
    public boolean hasPremiumSupport() { return premiumSupport; }
    public void setPremiumSupport(boolean premiumSupport) { this.premiumSupport = premiumSupport; }
    
       @Override
    public String buildDigest(List<Article> articles) {
        StringBuilder sb = new StringBuilder();
        sb.append("Paid Digest for ").append(getName()).append(":\n");
        int count = 0;
        for (Article a : articles) {
            if (getPreferences().contains(a.getCategory())) {
                sb.append(a).append("\n");
                count++;
                if (count >= maxArticles) break;
            }
        }
        sb.append("Total articles shown: ").append(count);
        return sb.toString();
    }
    
    
    public String buildDigest(List<Article> articles, String category) {
        StringBuilder sb = new StringBuilder();
        sb.append("Paid Digest for ").append(getName()).append(" filtered by category: ").append(category).append("\n");
        int count = 0;
        for (Article a : articles) {
            if (a.getCategory().equalsIgnoreCase(category)) {
                sb.append(a).append("\n");
                count++;
                if (count >= maxArticles) break;
            }
        }
        sb.append("Total articles shown: ").append(count);
        return sb.toString();
    }
    
    public void upgradePlan() {
        setPlan("Premium");
        maxArticles = 20;
        premiumSupport = true;
    }
}

