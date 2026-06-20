package com.codecool.vehicles;

import com.codecool.OceanWeather;
import com.codecool.util.Dice;

public class Sailboat extends Vessel {
    private String name = "Sailboat " + Dice.generateRandomNumber();
    private static final int NORMAL_SPEED = 100;

    public Sailboat(){
        super(NORMAL_SPEED);
    }

    @Override
    public void prepareForLap() {
        if(OceanWeather.isStormy()){
            actualSpeed = NORMAL_SPEED * Dice.randomSlow();
        }else{
            actualSpeed = NORMAL_SPEED;
        }
    }
}
