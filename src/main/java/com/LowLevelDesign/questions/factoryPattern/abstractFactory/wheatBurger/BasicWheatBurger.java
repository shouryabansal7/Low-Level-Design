package com.LowLevelDesign.questions.factoryPattern.abstractFactory.wheatBurger;

import com.LowLevelDesign.questions.factoryPattern.abstractFactory.Burger;

public class BasicWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Basic Wheat Burger with bun, patty, and ketchup!");
    }
}
