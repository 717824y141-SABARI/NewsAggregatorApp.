package com.news.aggregators;

import java.util.List;

public class FreeSubscriber extends Subscriber {
    private int maxArticles;
    private boolean adsEnabled;
    
    public FreeSubscriber(int id, String name, String email, List<String> preferences) {
        super(id, name, email, preferences, "Free");
        this.maxArticles = 3;
        this.adsEnabled = true;
    }
    
    public int getMaxArticles() { return maxArticles; }
    public void setMaxArticles(int maxArticles) { this.maxArticles = maxArticles; }
    
    public boolean isAdsEnabled() { return adsEnabled; }
    public void setAdsEnabled(boolean adsEnabled) { this.adsEnabled = adsEnabled; }
    
   
    @Override
    public String buildDigest(List<Article> articles) {
        StringBuilder sb = new StringBuilder();
        sb.append("Free Digest for ").append(getName()).append(":\n");
        int count = 0;
        for (Article a : articles) {
            if (getPreferences().contains(a.getCategory())) {
                sb.append(a).append("\n");
                count++;
                if (count >= maxArticles) break;
            }
        }
        sb.append("Total articles shown: ").append(count);
        if (adsEnabled) sb.append("\n[Ads Enabled]");
        return sb.toString();
    }
    
    public void disableAds() {
        adsEnabled = false;
    }
}
