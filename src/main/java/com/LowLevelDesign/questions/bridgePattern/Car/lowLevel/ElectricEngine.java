package com.LowLevelDesign.questions.bridgePattern.Car.lowLevel;

public class ElectricEngine implements Engine{

    @Override
    public void start() {
        System.out.println("Electric Engine Starting with ignition");
    }
}
