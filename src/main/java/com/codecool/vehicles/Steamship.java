package com.codecool.vehicles;

import com.codecool.util.Dice;

public class Steamship extends Vessel {
    private String name = Dice.randomName();
    private static final int NORMAL_SPEED = Dice.randomSpeed();

    public Steamship(){
        super(NORMAL_SPEED);
    }

    @Override
    public void prepareForLap() {
        if(Dice.getIsOilSick()){
            actualSpeed = NORMAL_SPEED*0.75;
        }else{
            actualSpeed = NORMAL_SPEED;
        }
    }
}
