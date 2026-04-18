package com.LowLevelDesign.questions.strategyPattern.robot;

import com.LowLevelDesign.questions.strategyPattern.robot.flyingStrategy.FlyableRobot;
import com.LowLevelDesign.questions.strategyPattern.robot.walkingStrategy.WalkableRobot;

public class CompanionRobot extends Robot{

    public CompanionRobot(WalkableRobot w, FlyableRobot f) {
        super(w, f);
    }

    public void projection() {
        System.out.println("Displaying friendly companion features...");
    }
}
