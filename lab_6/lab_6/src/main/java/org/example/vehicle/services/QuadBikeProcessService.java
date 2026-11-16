package org.example.vehicle.services;

import org.example.vehicle.core.interfaces.special.VehicleProcessManager;
import org.example.vehicle.core.interfaces.special.QuadBikeSpecialProcessor;
import org.example.vehicle.core.models.Vehicle;

public class QuadBikeProcessService implements VehicleProcessManager, QuadBikeSpecialProcessor {


    @Override
    public void refuel(Vehicle vehicle) {
        System.out.println("refueling quad bike " + vehicle.getBrand() + " " + vehicle.getModel() + " with fuel...");
        vehicle.setEnergyLevel(100.0);
        System.out.println("-> refueling completed. ready for off-road adventure.");
    }

    @Override
    public void repair(Vehicle vehicle) {
        System.out.println("quad bike is in the garage. replacing bent suspension arms and worn CV joint boots...");
        vehicle.setBroken(false);
        System.out.println("-> repair completed. chassis is fully functional.");
    }

    @Override
    public void service(Vehicle vehicle) {
        System.out.println("performing quad bike maintenance: changing differential oils, air filter cleaning, and chassis greasing.");
        System.out.println("-> maintenance successfully completed.");
    }

    @Override
    public void performTechnicalInspection(Vehicle vehicle) {
        System.out.println("inspecting quad bike: checking steering linkages, winch operation, and lighting systems...");
        if (!vehicle.isBroken()) {
            vehicle.setInspectionPassed(true);
            System.out.println("-> quad bike technical inspection passed.");
        } else {
            System.out.println("-> [error] inspection failed: critical defects found in steering or brakes!");
        }
    }


    @Override
    public void serviceAllWheelDrive(Vehicle vehicle) {
        System.out.println("checking 4wd actuators, differential locks, and changing gear oil in front and rear gearboxes...");
        System.out.println("-> all-wheel drive system is fully functional and ready.");
    }

    @Override
    public void flushCoolingRadiator(Vehicle vehicle) {
        System.out.println("flushing dirt, clay, and debris from the cooling radiator cores using a low-pressure water jet...");
        System.out.println("-> radiator cores are perfectly clean. cooling efficiency restored.");
    }
}
