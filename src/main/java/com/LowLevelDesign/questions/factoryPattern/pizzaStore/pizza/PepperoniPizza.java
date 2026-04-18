package com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizza;

public class PepperoniPizza extends Pizza{

    public PepperoniPizza(){
        this.dough = "thin crust";
        this.sauce = "tomato";
        this.toppings.add("cheese");
        this.toppings.add("pepperoni");
        this.name="Pepperoni Pizza";
    }
}
