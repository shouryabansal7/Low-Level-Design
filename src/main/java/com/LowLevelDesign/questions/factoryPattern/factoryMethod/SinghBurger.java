package com.LowLevelDesign.questions.factoryPattern.factoryMethod;

import com.LowLevelDesign.questions.factoryPattern.factoryMethod.burger.BasicBurger;
import com.LowLevelDesign.questions.factoryPattern.factoryMethod.burger.PremiumBurger;
import com.LowLevelDesign.questions.factoryPattern.factoryMethod.burger.StandardBurger;

public class SinghBurger implements BurgerFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new BasicBurger();
        } else if (type.equalsIgnoreCase("standard")) {
            return new StandardBurger();
        } else if (type.equalsIgnoreCase("premium")) {
            return new PremiumBurger();
        } else {
            System.out.println("Invalid burger type!");
            return null;
        }
    }
}
