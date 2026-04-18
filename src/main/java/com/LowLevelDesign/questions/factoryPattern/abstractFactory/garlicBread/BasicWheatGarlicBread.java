package com.LowLevelDesign.questions.factoryPattern.abstractFactory.garlicBread;

import com.LowLevelDesign.questions.factoryPattern.abstractFactory.GarlicBread;

public class BasicWheatGarlicBread implements GarlicBread {
    public void prepare() {
        System.out.println("Preparing Basic Wheat Garlic Bread with butter and garlic!");
    }
}
