package com.LowLevelDesign.questions.strategyPattern.vehicle;

import com.LowLevelDesign.questions.strategyPattern.vehicle.drivingStrategy.NormalDrivingStrategy;

public class OffRoadVehicle extends Vehicle{

    public OffRoadVehicle(){
        super(new NormalDrivingStrategy());
    }
}
