package com.LowLevelDesign.questions.strategyPattern.robot;

import com.LowLevelDesign.questions.strategyPattern.robot.flyingStrategy.FlyableRobot;
import com.LowLevelDesign.questions.strategyPattern.robot.walkingStrategy.WalkableRobot;

public abstract class Robot {

    protected WalkableRobot walkBehavior;
    protected FlyableRobot flyBehavior;

    public Robot(WalkableRobot w, FlyableRobot f) {
        this.walkBehavior = w;
        this.flyBehavior = f;
    }

    public void walk() {
        walkBehavior.walk();
    }

    public void fly() {
        flyBehavior.fly();
    }

    public abstract void projection();
}
