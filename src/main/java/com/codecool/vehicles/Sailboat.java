package com.codecool.vehicles;

public class Sailboat extends Vessel {
    private String name;
    private static final int NORMAL_SPEED = 100;

    public Sailboat(){
        super(NORMAL_SPEED);
    }

    @Override
    public void prepareForLap() {

    }
}
