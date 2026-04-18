package com.LowLevelDesign.questions.strategyPattern.vehicle.drivingStrategy;

public class SportsDrivingStrategy implements DrivingStrategy{
    @Override
    public void driving() {
        System.out.println("Sports Driving Strategy");
    }
}
