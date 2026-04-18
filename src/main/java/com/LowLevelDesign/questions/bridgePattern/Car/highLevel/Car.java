package com.LowLevelDesign.questions.bridgePattern.Car.highLevel;

import com.LowLevelDesign.questions.bridgePattern.Car.lowLevel.Engine;

public abstract class Car {

    Engine engine;
    public abstract void drive();

    public Car(Engine engine){
        this.engine = engine;
    }
}
