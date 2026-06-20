package com.codecool;

import com.codecool.vehicles.Sailboat;
import com.codecool.vehicles.Steamship;
import com.codecool.vehicles.Submarine;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static void createVessel(OceanRace oceanRace){
        for(int i = 0; i < 10; i++){
            oceanRace.registerRacer(new Sailboat());
            oceanRace.registerRacer(new Steamship());
            oceanRace.registerRacer(new Submarine());
        }
    }

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        OceanRace oceanRace = new OceanRace();
        createVessel(oceanRace);

        oceanRace.simulateRace();
        oceanRace.printRaceResults();
    }
}