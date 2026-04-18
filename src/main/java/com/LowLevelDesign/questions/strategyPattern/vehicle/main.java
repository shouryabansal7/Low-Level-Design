package com.LowLevelDesign.questions.strategyPattern.vehicle;

public class main {

    public static void main(String[] args) {
        Vehicle normalVehicle = new NormalRoadVehicle();
        Vehicle offRoadVehicle = new OffRoadVehicle();
        Vehicle sportsRoadVehicle = new SportsRoadVehicle();

        normalVehicle.drive();
        offRoadVehicle.drive();
        sportsRoadVehicle.drive();
    }
}
