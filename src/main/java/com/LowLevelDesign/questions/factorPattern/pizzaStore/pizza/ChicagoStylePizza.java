package com.LowLevelDesign.questions.factorPattern.pizzaStore.pizza;

public class ChicagoStylePizza extends Pizza{
    public ChicagoStylePizza(){
        this.dough = "deep crust";
        this.sauce = "tomato";
        this.toppings.add("cheese");
        this.toppings.add("capsicum");
        this.name="Chicago Style Pizza";
    }
}
