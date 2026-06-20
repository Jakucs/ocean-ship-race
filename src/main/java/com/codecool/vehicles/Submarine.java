package com.codecool.vehicles;

import com.codecool.util.Dice;

public class Submarine extends Vessel{
    private String name = "Submarine: " + Dice.generateRandomNumber();
    private static final int NORMAL_SPEED = 100;
    private int roundsLeftStopped = 0;

    public Submarine(){
        super(NORMAL_SPEED);
    }

    @Override
    public void prepareForLap() {
        if(roundsLeftStopped>0){
            actualSpeed = 0;
            roundsLeftStopped--;
        } else{
            actualSpeed = NORMAL_SPEED;
            if(Dice.randomBreakDown()){
                roundsLeftStopped=2;
                actualSpeed=0;
            }else {
                actualSpeed = NORMAL_SPEED;
            }
        }
    }
}
