package com.LowLevelDesign.questions.decoratorPattern.pizzaShop.toppings;

import com.LowLevelDesign.questions.decoratorPattern.pizzaShop.pizza.BasePizza;

public class Tomato extends Toppings{
    public BasePizza basePizza;
    public String description = "Tomato";

    public Tomato(BasePizza basePizza){
        this.basePizza=basePizza;
    }

    @Override
    public int cost() {
        return basePizza.cost() + 50;
    }

    @Override
    public String getDescription() {
        return description + " toppings on " + basePizza.getDescription();
    }
}
