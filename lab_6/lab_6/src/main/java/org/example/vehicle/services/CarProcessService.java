package org.example.vehicle.services;

import org.example.vehicle.core.interfaces.special.VehicleProcessManager;
import org.example.vehicle.core.interfaces.special.CarSpecialProcessor;
import org.example.vehicle.core.models.Vehicle;

public class CarProcessService implements VehicleProcessManager, CarSpecialProcessor {



    @Override
    public void refuel(Vehicle vehicle) {
        System.out.println("refueling car " + vehicle.getBrand() + " " + vehicle.getModel() + " with fuel...");
        vehicle.setEnergyLevel(100.0);
        System.out.println("-> refueling successfully completed. fuel level: 100%.");
    }

    @Override
    public void repair(Vehicle vehicle) {
        System.out.println("car is sent to the repair bay. replacing faulty components and parts...");
        vehicle.setBroken(false);
        System.out.println("-> repair completed. car is fully operational.");
    }

    @Override
    public void service(Vehicle vehicle) {
        System.out.println("performing routine car maintenance: changing engine oil, oil filter, and air filter.");
        vehicle.setEnergyLevel(100.0);
        System.out.println("-> routine maintenance successfully completed.");
    }

    @Override
    public void performTechnicalInspection(Vehicle vehicle) {
        System.out.println("moving car to the diagnostic lane for inspection. checking brakes, lights, and exhaust emissions...");
        if (!vehicle.isBroken()) {
            vehicle.setInspectionPassed(true);
            System.out.println("-> technical inspection passed. diagnostic card issued.");
        } else {
            System.out.println("-> [error] inspection failed: vehicle has critical malfunctions!");
        }
    }



    @Override
    public void runElectronicDiagnostics(Vehicle vehicle) {
        System.out.println("connecting obd-ii scanner to the ecu of car " + vehicle.getBrand() + "...");
        System.out.println("-> scanning complete. no error codes found in engine or transmission units.");
    }

    @Override
    public void checkClimateControl(Vehicle vehicle) {
        System.out.println("checking freon pressure in the air conditioning system and replacing cabin filter...");
        System.out.println("-> climate control unit operates in standard mode.");
    }
}
