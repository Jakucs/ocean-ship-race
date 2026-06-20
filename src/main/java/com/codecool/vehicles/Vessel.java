package com.codecool.vehicles;

import com.codecool.util.Dice;

public abstract class Vessel {
    private String name;
    private double distanceTravelled = 0;
    protected double actualSpeed;
    private double normalSpeed;
    public abstract void prepareForLap();
    public void moveForADay(){
        distanceTravelled+=actualSpeed;
    };

    public Vessel(int normalSpeed){
        this.name = Dice.randomName();
        this.normalSpeed = normalSpeed;
    }



    public String getName() {
        return name;
    }

    public double getDistanceTravelled() {
        return distanceTravelled;
    }

    @Override
    public String toString(){
        return name + " | " + this.getClass().getSimpleName() + " | " + getDistanceTravelled() + " km";


    }
}