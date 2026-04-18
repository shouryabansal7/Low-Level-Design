package com.LowLevelDesign.questions.factoryPattern.abstractFactory.burger;

import com.LowLevelDesign.questions.factoryPattern.abstractFactory.Burger;

public class StandardBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Standard Burger with bun, patty, cheese, and lettuce!");
    }
}
