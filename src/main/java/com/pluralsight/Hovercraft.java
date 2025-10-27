package com.pluralsight;

public class Hovercraft extends Vehicle {

    private int numFanMotors;
    private boolean boatingLicense;

    public Hovercraft(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, String transmissionType, int numberOfHeadlights, boolean hasInterior, int numFanMotors, boolean boatingLicense) {
        super(color, numberOfPassengers, cargoCapacity, fuelCapacity, transmissionType, numberOfHeadlights, hasInterior);
        this.numFanMotors = numFanMotors;
        this.boatingLicense = boatingLicense;
    }

    public int getNumFanMotors() {
        return numFanMotors;
    }

    public boolean isBoatingLicense() {
        return boatingLicense;
    }

    public void setNumFanMotors(int numFanMotors) {
        this.numFanMotors = numFanMotors;
    }

    public void setBoatingLicense(boolean boatingLicense) {
        this.boatingLicense = boatingLicense;
    }
}
