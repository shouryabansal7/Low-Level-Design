package com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizza;

import java.util.ArrayList;
import java.util.List;

public abstract class Pizza {

    String name;
    String dough;
    String sauce;
    List<String> toppings = new ArrayList<>();

    public void prepare(){
        System.out.println("Preparing "+name);
        System.out.println("Tossing dough...");
        System.out.println("Adding Sauce...");
        System.out.println("Adding toppings: ");
        for(String topping:toppings){
            System.out.println(" " + topping);
        }
    }

    public void cut(){
        System.out.println(
                "Cutting pizza into diagonal slices"
        );
    }

    public void box(){
        System.out.println(
                "Putting the pizza in a box"
        );
    }

    public void bake(){
        System.out.println(
                "Baking the pizza in the oven at 250 degrees"
        );
    }
}
