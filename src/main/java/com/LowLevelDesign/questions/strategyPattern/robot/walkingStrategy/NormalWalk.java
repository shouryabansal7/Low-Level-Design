package com.LowLevelDesign.questions.strategyPattern.robot.walkingStrategy;

public class NormalWalk implements WalkableRobot{
    @Override
    public void walk() {
        System.out.println("Walking normally...");
    }
}
