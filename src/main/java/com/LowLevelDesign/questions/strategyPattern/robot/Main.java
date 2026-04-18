package com.LowLevelDesign.questions.strategyPattern.robot;

import com.LowLevelDesign.questions.strategyPattern.robot.flyingStrategy.NoFly;
import com.LowLevelDesign.questions.strategyPattern.robot.walkingStrategy.NormalWalk;

public class Main {

    public static void main(String[] args) {
        Robot robot1 = new CompanionRobot(new NormalWalk(), new NoFly());
        robot1.walk();
        robot1.fly();
        robot1.projection();

        System.out.println("--------------------");
    }
}
