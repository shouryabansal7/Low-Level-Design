package com.LowLevelDesign.questions.bridgePattern.Car.highLevel;

import com.LowLevelDesign.questions.bridgePattern.Car.lowLevel.Engine;

public class SedanCar extends Car{

    public SedanCar(Engine engine){
        super(engine);
    }
    @Override
    public void drive() {
        engine.start();
        System.out.println("Driving Sedan Car");
    }
}
