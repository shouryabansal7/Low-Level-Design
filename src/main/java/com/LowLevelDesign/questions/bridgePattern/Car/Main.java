package com.LowLevelDesign.questions.bridgePattern.Car;

import com.LowLevelDesign.questions.bridgePattern.Car.highLevel.Car;
import com.LowLevelDesign.questions.bridgePattern.Car.highLevel.SUV;
import com.LowLevelDesign.questions.bridgePattern.Car.highLevel.SedanCar;
import com.LowLevelDesign.questions.bridgePattern.Car.lowLevel.DieselEngine;
import com.LowLevelDesign.questions.bridgePattern.Car.lowLevel.ElectricEngine;
import com.LowLevelDesign.questions.bridgePattern.Car.lowLevel.Engine;

public class Main {

    public static void main(String[] args) {

        Engine electric = new ElectricEngine();
        Engine diesel = new DieselEngine();

        Car sedan = new SedanCar(electric);
        sedan.drive();

        Car suv = new SUV(diesel);
        suv.drive();
    }

}
