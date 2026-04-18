package com.LowLevelDesign.questions.factoryPattern.factoryMethod.wheatBurger;

import com.LowLevelDesign.questions.factoryPattern.factoryMethod.Burger;

public class StandardWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Standard Wheat Burger with bun, patty, cheese, and lettuce!");
    }
}