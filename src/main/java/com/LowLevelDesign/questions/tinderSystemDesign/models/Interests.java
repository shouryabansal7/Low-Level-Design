package com.LowLevelDesign.questions.tinderSystemDesign.models;

public class Interests {
    String category;
    String name;

    public Interests() {
        name = "";
        category = "";
    }

    public Interests(String n, String c) {
        name = n;
        category = c;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }
}
