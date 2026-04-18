package com.LowLevelDesign.questions.factoryPattern.abstractFactory;

public interface MealFactory {
    Burger createBurger(String type);
    GarlicBread createGarlicBread(String type);
}
