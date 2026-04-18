package com.LowLevelDesign.questions.strategyPattern.robot.flyingStrategy;

public class NormalFlying implements FlyableRobot{

    @Override
    public void fly() {
        System.out.println("Flying normally...");
    }
}
