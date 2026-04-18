package com.LowLevelDesign.questions.strategyPattern.vehicle;

import com.LowLevelDesign.questions.strategyPattern.vehicle.drivingStrategy.DrivingStrategy;
import com.LowLevelDesign.questions.strategyPattern.vehicle.drivingStrategy.SportsDrivingStrategy;

public class SportsRoadVehicle extends Vehicle{

    public SportsRoadVehicle(){
        super(new SportsDrivingStrategy());
    }
}
