package com.LowLevelDesign.questions.decoratorPattern.pizzaShop.pizza;

public class MargharitaPizza extends BasePizza{

    public String description = "Margharita Pizza";
    public int cost() {
        return 100;
    }

    public String getDescription(){
        return description;
    }
}
