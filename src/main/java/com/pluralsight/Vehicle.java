package com.pluralsight;

public class Vehicle {
    protected String color;
    protected int numberOfPassengers;
    protected int cargoCapacity;
    protected int fuelCapacity;
    protected String transmissionType;
    protected int numberOfHeadlights;
    protected boolean hasInterior;

    public Vehicle(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, String transmissionType, int numberOfHeadlights, boolean hasInterior) {
        this.color = color;
        this.numberOfPassengers = numberOfPassengers;
        this.cargoCapacity = cargoCapacity;
        this.fuelCapacity = fuelCapacity;
        this.transmissionType = transmissionType;
        this.numberOfHeadlights = numberOfHeadlights;
        this.hasInterior = hasInterior;
    }

    public String getColor() {
        return color;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    public int getCargoCapacity() {
        return cargoCapacity;
    }

    public int getFuelCapacity() {
        return fuelCapacity;
    }

    public String getTransmissionType() {
        return transmissionType;
    }

    public int getNumberOfHeadlights() {
        return numberOfHeadlights;
    }

    public boolean isHasInterior() {
        return hasInterior;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

    public void setCargoCapacity(int cargoCapacity) {
        this.cargoCapacity = cargoCapacity;
    }

    public void setFuelCapacity(int fuelCapacity) {
        this.fuelCapacity = fuelCapacity;
    }

    public void setTransmissionType(String transmissionType) {
        this.transmissionType = transmissionType;
    }

    public void setNumberOfHeadlights(int numberOfHeadlights) {
        this.numberOfHeadlights = numberOfHeadlights;
    }

    public void setHasInterior(boolean hasInterior) {
        this.hasInterior = hasInterior;
    }
}
