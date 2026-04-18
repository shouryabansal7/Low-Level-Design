package com.LowLevelDesign.questions.factoryPattern.abstractFactory.garlicBread;

import com.LowLevelDesign.questions.factoryPattern.abstractFactory.GarlicBread;

public class CheeseGarlicBread implements GarlicBread {
    public void prepare() {
        System.out.println("Preparing Cheese Garlic Bread with extra cheese and butter!");
    }
}

