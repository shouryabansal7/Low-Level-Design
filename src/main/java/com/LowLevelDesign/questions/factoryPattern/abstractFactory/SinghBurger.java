package com.LowLevelDesign.questions.factoryPattern.abstractFactory;

import com.LowLevelDesign.questions.factoryPattern.abstractFactory.burger.BasicBurger;
import com.LowLevelDesign.questions.factoryPattern.abstractFactory.burger.PremiumBurger;
import com.LowLevelDesign.questions.factoryPattern.abstractFactory.burger.StandardBurger;
import com.LowLevelDesign.questions.factoryPattern.abstractFactory.garlicBread.BasicGarlicBread;
import com.LowLevelDesign.questions.factoryPattern.abstractFactory.garlicBread.CheeseGarlicBread;

public class SinghBurger implements MealFactory {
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

    public GarlicBread createGarlicBread(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new BasicGarlicBread();
        } else if (type.equalsIgnoreCase("cheese")) {
            return new CheeseGarlicBread();
        } else {
            System.out.println("Invalid Garlic bread type!");
            return null;
        }
    }
}
