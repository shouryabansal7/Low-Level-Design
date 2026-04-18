package com.LowLevelDesign.questions.proxyPattern.protectionPattern;

public class User {
    public String name;
    public boolean premiumMembership;

    public User(String name, boolean isPremium) {
        this.name = name;
        this.premiumMembership = isPremium;
    }
}
