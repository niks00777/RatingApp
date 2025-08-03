package com.restaurant;

public class ChineseCuisine extends Cuisine{

    private  String key;
    private String cuisineName;

    public ChineseCuisine() {
    }

    public ChineseCuisine(String key, String cuisineName) {
        this.key = key;
        this.cuisineName = cuisineName;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getCuisineName() {
        return cuisineName;
    }

    public void setCuisineName(String cuisineName) {
        this.cuisineName = cuisineName;
    }
}
