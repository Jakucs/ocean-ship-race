package com.codecool;

import com.codecool.vehicles.Vessel;

import java.util.ArrayList;
import java.util.List;

public class OceanRace {

    List<Vessel> vessels = new ArrayList<>();
    private int NUMBER_OF_LAPS = 50;

    public OceanRace(){

    }

    public void registerRacer(Vessel vessel){
        vessels.add(vessel);
    }

    public void simulateRace(){
        for(int i = 0; i<NUMBER_OF_LAPS; i++){
            for(Vessel vessel : vessels){
                vessel.prepareForLap();
                vessel.moveForADay();
            }
        }
    }

    public void printRaceResults(){
        System.out.println("=== RACE RESULTS ===");
        for(Vessel vessel : vessels){
            System.out.println("vessel: " + vessel);
        }
    }

    public boolean isOilSlickActive(){
        return false;
    }
}
