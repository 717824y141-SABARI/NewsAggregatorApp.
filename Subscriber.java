package com.news.aggregators;

import java.util.List;

public class Subscriber {

    private int id;
    private String name;
    private String email;
    private List<String> preferences;
    private String plan;

    public Subscriber(int id, String name, String email, List<String> preferences, String plan) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.preferences = preferences;
        this.plan = plan;
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<String> getPreferences() { return preferences; }
    public void setPreferences(List<String> preferences) { this.preferences = preferences; }

    public String getPlan() { return plan; }
    protected void setPlan(String plan) { this.plan = plan; }

    
    public String buildDigest(List<Article> articles) {
        StringBuilder sb = new StringBuilder();
        sb.append("Digest for ").append(name).append(" (").append(plan).append("):\n\n");
        int count = 0;

        if (articles != null && preferences != null) {
            for (Article a : articles) {
                String category = a.getCategory();
                if (category != null && preferences.contains(category)) {
                    sb.append(a).append("\n\n");
                    count++;
                }
            }
        }

        sb.append("Total articles: ").append(count);
        return sb.toString();
    }

    public void addPreference(String category) {
        preferences.add(category);
    }

    public void removePreference(String category) {
        preferences.remove(category);
    }

    @Override
    public String toString() {
        return "Subscriber{id=" + id + ", name='" + name + "', email='" + email + "', plan='" + plan + "'}";
    }
}
