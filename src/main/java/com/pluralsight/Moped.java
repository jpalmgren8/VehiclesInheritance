package com.pluralsight;

public class Moped extends Vehicle{

    private boolean specialLicense;

    public Moped(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, String transmissionType, int numberOfHeadlights, boolean hasInterior, boolean specialLicense) {
        super(color, numberOfPassengers, cargoCapacity, fuelCapacity, transmissionType, numberOfHeadlights, hasInterior);
        this.specialLicense = specialLicense;
    }

    public boolean isSpecialLicense() {
        return specialLicense;
    }

    public void setSpecialLicense(boolean specialLicense) {
        this.specialLicense = specialLicense;
    }
}
