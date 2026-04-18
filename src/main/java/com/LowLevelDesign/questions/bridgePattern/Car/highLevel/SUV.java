package com.LowLevelDesign.questions.bridgePattern.Car.highLevel;

import com.LowLevelDesign.questions.bridgePattern.Car.lowLevel.Engine;

public class SUV extends Car{

    public SUV(Engine engine){
        super(engine);
    }
    @Override
    public void drive() {
        engine.start();
        System.out.println("Driving SUV Car");
    }
}
