package com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizza;

public class MargharitaPizza extends Pizza{
    public MargharitaPizza(){
        this.dough = "thin crust";
        this.sauce = "tomato";
        this.toppings.add("cheese");
        this.name="Margharita";
    }
}
