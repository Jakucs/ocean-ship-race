package com.codecool.vehicles;

public class Submarine extends Vessel{
    private String name;
    private static final int NORMAL_SPEED = 100;

    public Submarine(){
        super(NORMAL_SPEED);
    }

    @Override
    public void prepareForLap() {

    }
}
