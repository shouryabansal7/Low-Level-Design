package com.LowLevelDesign.questions.factorPattern.pizzaStore.pizzaStore;

import com.LowLevelDesign.questions.factorPattern.pizzaStore.pizza.Pizza;

public abstract class PizzaStore {

    public Pizza orderPizza(String type){
        Pizza pizza;

        pizza = createPizza(type);

        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }

    abstract Pizza createPizza(String type);
}
