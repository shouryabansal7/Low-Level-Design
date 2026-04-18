package com.LowLevelDesign.questions.factoryPattern.factoryMethod.burger;

import com.LowLevelDesign.questions.factoryPattern.factoryMethod.Burger;

public class StandardBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Standard Burger with bun, patty, cheese, and lettuce!");
    }
}
