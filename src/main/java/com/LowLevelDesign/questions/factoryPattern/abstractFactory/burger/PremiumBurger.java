package com.LowLevelDesign.questions.factoryPattern.abstractFactory.burger;

import com.LowLevelDesign.questions.factoryPattern.abstractFactory.Burger;

public class PremiumBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Premium Burger with gourmet bun, premium patty, cheese, lettuce, and secret sauce!");
    }
}
