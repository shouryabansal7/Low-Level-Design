package com.LowLevelDesign.questions.factoryPattern.factoryMethod.burger;

import com.LowLevelDesign.questions.factoryPattern.factoryMethod.Burger;

public class BasicBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Basic Burger with bun, patty, and ketchup!");
    }
}
