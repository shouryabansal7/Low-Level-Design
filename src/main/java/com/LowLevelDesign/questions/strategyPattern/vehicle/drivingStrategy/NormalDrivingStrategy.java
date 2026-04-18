package com.LowLevelDesign.questions.strategyPattern.vehicle.drivingStrategy;

public class NormalDrivingStrategy implements DrivingStrategy{

    @Override
    public void driving() {
        System.out.println("Normal Driving Strategy");
    }

}
