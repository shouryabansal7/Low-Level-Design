package com.LowLevelDesign.questions.decoratorPattern.pizzaShop.toppings;

import com.LowLevelDesign.questions.decoratorPattern.pizzaShop.pizza.BasePizza;

public class Onion extends Toppings{
    public BasePizza basePizza;
    public String description = "Onion";

    public Onion(BasePizza basePizza){
        this.basePizza=basePizza;
    }

    @Override
    public int cost() {
        return basePizza.cost() + 40;
    }

    @Override
    public String getDescription() {
        return description + " toppings on " + basePizza.getDescription();
    }
}
