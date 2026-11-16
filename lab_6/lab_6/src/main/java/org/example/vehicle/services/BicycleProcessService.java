
package org.example.vehicle.services;

import org.example.vehicle.core.interfaces.special.VehicleProcessManager;
import org.example.vehicle.core.interfaces.special.BicycleSpecialProcessor;
import org.example.vehicle.core.models.Vehicle;

public class BicycleProcessService implements VehicleProcessManager, BicycleSpecialProcessor {


    @Override
    public void refuel(Vehicle vehicle) {
        System.out.println("bicycle " + vehicle.getBrand() + " " + vehicle.getModel() + " doesn't need fuel. checking tire pressure...");
        vehicle.setEnergyLevel(100.0);
        System.out.println("-> tires inflated. muscle power resource is ready at 100%.");
    }

    @Override
    public void repair(Vehicle vehicle) {
        System.out.println("bicycle is on the repair stand. replacing worn brake pads and cables...");
        vehicle.setBroken(false);
        System.out.println("-> repair completed. bicycle is fully functional.");
    }

    @Override
    public void service(Vehicle vehicle) {
        System.out.println("performing seasonal maintenance: complete overhaul of hubs, frame cleaning, and bearing lubrication.");
        System.out.println("-> seasonal maintenance successfully completed.");
    }

    @Override
    public void performTechnicalInspection(Vehicle vehicle) {
        System.out.println("checking bicycle safety: assessing brakes, handlebar play, and reflectors...");
        if (!vehicle.isBroken()) {
            vehicle.setInspectionPassed(true);
            System.out.println("-> inspection passed. bicycle is approved for use.");
        } else {
            System.out.println("-> [error] inspection failed: critical malfunctions detected!");
        }
    }


    @Override
    public void adjustChainTension(Vehicle vehicle) {
        System.out.println("cleaning the chain, adjusting rear derailleur tension, and applying lubricant...");
        System.out.println("-> chain drive adjusted and lubricated.");
    }

    @Override
    public void alignmentWheelSpokes(Vehicle vehicle) {
        System.out.println("mounting the wheel on the truing stand. fixing rim wobble by tightening spokes with a tensiometer...");
        System.out.println("-> wheel geometry restored, spokes tightened evenly.");
    }
}
