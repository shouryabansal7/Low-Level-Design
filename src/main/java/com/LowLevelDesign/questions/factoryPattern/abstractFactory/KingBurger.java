package com.LowLevelDesign.questions.factoryPattern.abstractFactory;

import com.LowLevelDesign.questions.factoryPattern.abstractFactory.garlicBread.BasicWheatGarlicBread;
import com.LowLevelDesign.questions.factoryPattern.abstractFactory.garlicBread.CheeseWheatGarlicBread;
import com.LowLevelDesign.questions.factoryPattern.abstractFactory.wheatBurger.BasicWheatBurger;
import com.LowLevelDesign.questions.factoryPattern.abstractFactory.wheatBurger.PremiumWheatBurger;
import com.LowLevelDesign.questions.factoryPattern.abstractFactory.wheatBurger.StandardWheatBurger;

public class KingBurger implements MealFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new BasicWheatBurger();
        } else if (type.equalsIgnoreCase("standard")) {
            return new StandardWheatBurger();
        } else if (type.equalsIgnoreCase("premium")) {
            return new PremiumWheatBurger();
        } else {
            System.out.println("Invalid burger type!");
            return null;
        }
    }

    public GarlicBread createGarlicBread(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new BasicWheatGarlicBread();
        } else if (type.equalsIgnoreCase("cheese")) {
            return new CheeseWheatGarlicBread();
        } else {
            System.out.println("Invalid Garlic bread type!");
            return null;
        }
    }
}
