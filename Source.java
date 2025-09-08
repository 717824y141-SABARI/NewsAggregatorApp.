package com.news.aggregators;

public class Source {
    private String sourceId;
    private String name;
    private String category;
    private double trustScore;
    private static int sourceCount = 0;
    
    public Source(String name, String category, double trustScore) {
        sourceCount++;
        this.sourceId = "SRC" + sourceCount;
        this.name = name;
        this.category = category;
        this.trustScore = trustScore;
    }
    
    public String getSourceId() { return sourceId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public double getTrustScore() { return trustScore; }
    public void setTrustScore(double trustScore) { this.trustScore = trustScore; }
    
    @Override
    public String toString() {
        return "Source{id=" + sourceId + ", name='" + name + "', category='" + category + "', trustScore=" + trustScore + "}";
    }
}
