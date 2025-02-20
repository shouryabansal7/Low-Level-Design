package com.LowLevelDesign.questions.decoratorPattern.pizzaShop.pizza;

public class FarmersDelightPizza extends BasePizza{
    public String description = "Farmers Delight Pizza";
    public int cost() {
        return 150;
    }

    public String getDescription(){
        return description;
    }
}
