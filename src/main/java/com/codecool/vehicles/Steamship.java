package com.codecool.vehicles;

public class Steamship extends Vessel {
    private String name;
    private static final int NORMAL_SPEED = 100;

    public Steamship(){
        super(NORMAL_SPEED);
    }

    @Override
    public void prepareForLap() {

    }
}
