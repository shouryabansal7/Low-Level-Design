package com.LowLevelDesign.questions.strategyPattern.robot.flyingStrategy;

public class NoFly implements FlyableRobot{

    @Override
    public void fly() {
        System.out.println("Cannot Fly");
    }
}
