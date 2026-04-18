package com.LowLevelDesign.questions.factoryPattern.abstractFactory.wheatBurger;

import com.LowLevelDesign.questions.factoryPattern.abstractFactory.Burger;

public class PremiumWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Premium Wheat Burger with gourmet bun, premium patty, cheese, lettuce, and secret sauce!");
    }
}
