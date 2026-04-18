package com.LowLevelDesign.questions.factoryPattern.simpleFactory.burger;

import com.LowLevelDesign.questions.factoryPattern.simpleFactory.Burger;

public class BasicBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Basic Burger with bun, patty, and ketchup!");
    }
}
