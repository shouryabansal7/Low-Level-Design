package com.LowLevelDesign.questions.decoratorPattern.pizzaShop.pizza;

public abstract class BasePizza {
    public String description;
    public abstract int cost();
    public abstract String getDescription();
}
