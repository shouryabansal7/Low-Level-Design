package com.LowLevelDesign.questions.factoryPattern.abstractFactory.garlicBread;

import com.LowLevelDesign.questions.factoryPattern.abstractFactory.GarlicBread;

public class CheeseWheatGarlicBread implements GarlicBread {
    public void prepare() {
        System.out.println("Preparing Cheese Wheat Garlic Bread with extra cheese and butter!");
    }
}
