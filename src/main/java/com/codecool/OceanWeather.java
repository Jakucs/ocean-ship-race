package com.codecool;

import com.codecool.util.Dice;

public class OceanWeather {
    private int CHANCE_OF_STORM = 30;
    private static boolean stormy;

    public void advance(){
        stormy = Dice.isStormy(CHANCE_OF_STORM);
    }

    public static boolean isStormy(){
        return stormy;
    }
}