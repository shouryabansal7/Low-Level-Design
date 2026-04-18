package com.LowLevelDesign.questions.factoryPattern.abstractFactory.garlicBread;

import com.LowLevelDesign.questions.factoryPattern.abstractFactory.GarlicBread;

public class BasicGarlicBread implements GarlicBread {
    public void prepare() {
        System.out.println("Preparing Basic Garlic Bread with butter and garlic!");
    }
}
