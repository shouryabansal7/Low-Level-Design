package com.LowLevelDesign.questions.factoryPattern.factoryMethod;

import com.LowLevelDesign.questions.factoryPattern.factoryMethod.wheatBurger.BasicWheatBurger;
import com.LowLevelDesign.questions.factoryPattern.factoryMethod.wheatBurger.PremiumWheatBurger;
import com.LowLevelDesign.questions.factoryPattern.factoryMethod.wheatBurger.StandardWheatBurger;

public class KingBurger implements BurgerFactory {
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
}