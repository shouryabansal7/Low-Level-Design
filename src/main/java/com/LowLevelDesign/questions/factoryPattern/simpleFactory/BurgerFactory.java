package com.LowLevelDesign.questions.factoryPattern.simpleFactory;

import com.LowLevelDesign.questions.factoryPattern.simpleFactory.burger.BasicBurger;
import com.LowLevelDesign.questions.factoryPattern.simpleFactory.burger.PremiumBurger;
import com.LowLevelDesign.questions.factoryPattern.simpleFactory.burger.StandardBurger;

public class BurgerFactory {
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
