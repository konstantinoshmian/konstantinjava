package org.example.vehicle;

import org.example.vehicle.core.models.Vehicle;
import org.example.vehicle.core.models.Vehicle.VehicleType;
import org.example.vehicle.services.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- starting vehicle process management system ---");

        Vehicle myCar = new Vehicle("a123bc", "toyota", "camry", "vin1111111", "john", "ice", VehicleType.CAR);
        Vehicle myBicycle = new Vehicle("none", "giant", "escape", "none", "alex", "muscle", VehicleType.BICYCLE);
        Vehicle myScooter = new Vehicle("none", "xiaomi", "m365", "none", "kate", "electric", VehicleType.SCOOTER);
        Vehicle myMotorcycle = new Vehicle("7777aa", "yamaha", "r6", "vin2222222", "max", "ice", VehicleType.MOTORCYCLE);
        Vehicle myQuadBike = new Vehicle("8888bb", "brp", "outlander", "vin3333333", "oliver", "ice", VehicleType.QUAD_BIKE);

        myCar.setBroken(true);
        myQuadBike.setBroken(true);


        System.out.println("\n--- processing car ---");
        CarProcessService carService = new CarProcessService();

        carService.refuel(myCar);
        carService.performTechnicalInspection(myCar);
        carService.repair(myCar);
        carService.performTechnicalInspection(myCar);
        carService.runElectronicDiagnostics(myCar);
        carService.checkClimateControl(myCar);


        System.out.println("\n--- processing bicycle ---");
        BicycleProcessService bicycleService = new BicycleProcessService();

        bicycleService.refuel(myBicycle);
        bicycleService.service(myBicycle);
        bicycleService.adjustChainTension(myBicycle);
        bicycleService.alignmentWheelSpokes(myBicycle);



        System.out.println("\n--- processing scooter ---");
        ScooterProcessService scooterService = new ScooterProcessService();

        scooterService.refuel(myScooter);
        scooterService.serviceFoldingMechanism(myScooter);
        scooterService.diagnosticBatteryCells(myScooter);


        System.out.println("\n--- processing motorcycle ---");
        MotorcycleProcessService motorcycleService = new MotorcycleProcessService();

        motorcycleService.refuel(myMotorcycle);
        motorcycleService.serviceSuspensionFork(myMotorcycle);
        motorcycleService.synchronizeFuelSystem(myMotorcycle);



        System.out.println("\n--- processing quad bike ---");
        QuadBikeProcessService quadBikeService = new QuadBikeProcessService();

        quadBikeService.repair(myQuadBike);
        quadBikeService.serviceAllWheelDrive(myQuadBike);
        quadBikeService.flushCoolingRadiator(myQuadBike);

        System.out.println("\n--- all processes executed successfully ---");
    }
}
