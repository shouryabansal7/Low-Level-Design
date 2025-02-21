package com.LowLevelDesign.questions.factorPattern.pizzaStore;

import com.LowLevelDesign.questions.factorPattern.pizzaStore.pizza.Pizza;
import com.LowLevelDesign.questions.factorPattern.pizzaStore.pizzaStore.ChicagoPizzaStore;
import com.LowLevelDesign.questions.factorPattern.pizzaStore.pizzaStore.NewYorkPizzaStore;
import com.LowLevelDesign.questions.factorPattern.pizzaStore.pizzaStore.PizzaStore;

public class Main {
    public static void main(String[] args) {

        PizzaStore chicagoPizzaStore = new ChicagoPizzaStore();
        PizzaStore newYorkPizzaStore = new NewYorkPizzaStore();

        Pizza pepperoni = newYorkPizzaStore.orderPizza("cheese");
        Pizza chicagoStyle = chicagoPizzaStore.orderPizza("ChicagoStyle");
    }
}
