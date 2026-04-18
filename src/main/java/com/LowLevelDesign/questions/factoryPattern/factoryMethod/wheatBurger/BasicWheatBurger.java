package com.LowLevelDesign.questions.factoryPattern.factoryMethod.wheatBurger;

import com.LowLevelDesign.questions.factoryPattern.factoryMethod.Burger;

public class BasicWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Basic Wheat Burger with bun, patty, and ketchup!");
    }
}
