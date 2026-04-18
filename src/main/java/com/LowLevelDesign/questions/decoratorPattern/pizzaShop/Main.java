package com.LowLevelDesign.questions.decoratorPattern.pizzaShop;

import com.LowLevelDesign.questions.decoratorPattern.pizzaShop.pizza.BasePizza;
import com.LowLevelDesign.questions.decoratorPattern.pizzaShop.pizza.MargharitaPizza;
import com.LowLevelDesign.questions.decoratorPattern.pizzaShop.toppings.Onion;
import com.LowLevelDesign.questions.decoratorPattern.pizzaShop.toppings.Tomato;

public class Main {
    public static void main(String[] args) {

        BasePizza order = new Onion(new MargharitaPizza());
        String desc= order.getDescription();
        int cost = order.cost();

        System.out.println(desc + " price is - " + cost);

        order = new Tomato(new Onion(new MargharitaPizza()));
        desc= order.getDescription();
        cost = order.cost();

        System.out.println(desc + " price is - " + cost);

    }
}
