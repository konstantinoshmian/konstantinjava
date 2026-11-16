package org.example.vehicle.services;

import org.example.vehicle.core.interfaces.special.VehicleProcessManager;
import org.example.vehicle.core.interfaces.special.MotorcycleSpecialProcessor;
import org.example.vehicle.core.models.Vehicle;

public class MotorcycleProcessService implements VehicleProcessManager, MotorcycleSpecialProcessor {


    @Override
    public void refuel(Vehicle vehicle) {
        System.out.println("refueling motorcycle " + vehicle.getBrand() + " " + vehicle.getModel() + " with high-octane fuel...");
        vehicle.setEnergyLevel(100.0);
        System.out.println("-> refueling completed. fuel tank is full.");
    }

    @Override
    public void repair(Vehicle vehicle) {
        System.out.println("motorcycle is placed on the lift. repairing damaged clutch levers and cables...");
        vehicle.setBroken(false);
        System.out.println("-> repair work completed. motorcycle is ready.");
    }

    @Override
    public void service(Vehicle vehicle) {
        System.out.println("performing motorcycle maintenance: checking drive chain slack, replacing spark plugs and oil.");
        System.out.println("-> motorcycle service successfully completed.");
    }

    @Override
    public void performTechnicalInspection(Vehicle vehicle) {
        System.out.println("inspecting motorcycle: checking brake system efficiency, tire tread wear, and exhaust sound level...");
        if (!vehicle.isBroken()) {
            vehicle.setInspectionPassed(true);
            System.out.println("-> motorcycle technical inspection passed successfully.");
        } else {
            System.out.println("-> [error] inspection failed: motorcycle has technical issues!");
        }
    }


    @Override
    public void serviceSuspensionFork(Vehicle vehicle) {
        System.out.println("disassembling the front suspension fork, changing hydraulic oil, and replacing oil seals...");
        System.out.println("-> front fork suspension serviced and calibrated.");
    }

    @Override
    public void synchronizeFuelSystem(Vehicle vehicle) {
        System.out.println("connecting vacuum gauges to synchronize throttle bodies or carburetors...");
        System.out.println("-> fuel system synchronization complete. idle speed stabilized.");
    }
}
