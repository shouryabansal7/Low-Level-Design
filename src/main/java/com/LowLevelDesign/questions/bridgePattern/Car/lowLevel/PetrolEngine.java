package com.LowLevelDesign.questions.bridgePattern.Car.lowLevel;

public class PetrolEngine implements Engine{
    @Override
    public void start() {
        System.out.println("Petrol Engine starting with ignition");
    }
}
