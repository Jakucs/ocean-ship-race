package com.codecool.vehicles;

public abstract class Vessel {
    private String name;
    private double distanceTravelled = 0;
    private double actualSpeed;

    public abstract void prepareForLap();
    private int moveForADay;


    public String getName() {
        return name;
    }

    public double getDistanceTravelled() {
        return distanceTravelled;
    }
}
