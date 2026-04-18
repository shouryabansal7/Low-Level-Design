package com.LowLevelDesign.questions.strategyPattern.vehicle;

import com.LowLevelDesign.questions.strategyPattern.vehicle.drivingStrategy.DrivingStrategy;

public class Vehicle{

    DrivingStrategy drivingStrategyObj;

    public Vehicle(DrivingStrategy drivingStrategy){
        drivingStrategyObj = drivingStrategy;
    }

    public void drive(){
        drivingStrategyObj.driving();
    }
}
