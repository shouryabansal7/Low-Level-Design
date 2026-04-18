package com.LowLevelDesign.questions.factoryPattern.pizzaStore;

import com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizza.Pizza;
import com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizzaStore.ChicagoPizzaStore;
import com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizzaStore.NewYorkPizzaStore;
import com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizzaStore.PizzaStore;

public class Main {
    public static void main(String[] args) {

        PizzaStore chicagoPizzaStore = new ChicagoPizzaStore();
        PizzaStore newYorkPizzaStore = new NewYorkPizzaStore();

        Pizza pepperoni = newYorkPizzaStore.orderPizza("cheese");
        Pizza chicagoStyle = chicagoPizzaStore.orderPizza("ChicagoStyle");
    }
}
