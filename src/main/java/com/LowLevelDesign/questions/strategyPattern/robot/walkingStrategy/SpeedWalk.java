package com.LowLevelDesign.questions.strategyPattern.robot.walkingStrategy;

public class SpeedWalk implements WalkableRobot{

    @Override
    public void walk() {
        System.out.println("Walking in Speed...");
    }

}
