package com.LowLevelDesign.questions.strategyPattern.vehicle;

import com.LowLevelDesign.questions.strategyPattern.vehicle.drivingStrategy.NormalDrivingStrategy;

public class NormalRoadVehicle extends Vehicle {

    public NormalRoadVehicle(){
        super(new NormalDrivingStrategy());
    }
}
