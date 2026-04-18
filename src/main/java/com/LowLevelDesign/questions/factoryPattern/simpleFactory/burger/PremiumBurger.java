package com.LowLevelDesign.questions.factoryPattern.simpleFactory.burger;

import com.LowLevelDesign.questions.factoryPattern.simpleFactory.Burger;

public class PremiumBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Premium Burger with gourmet bun, premium patty, cheese, lettuce, and secret sauce!");
    }
}
