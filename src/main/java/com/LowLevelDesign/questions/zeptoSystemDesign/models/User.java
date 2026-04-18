package com.LowLevelDesign.questions.zeptoSystemDesign.models;

public class User {
    private String name;
    private double x;
    private double y;
    private Cart cart;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public User(String name, double x, double y) {
        this.name = name;
        this.x = x;
        this.y = y;
        cart = new Cart();
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }
}
