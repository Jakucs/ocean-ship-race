package com.codecool;

import com.codecool.vehicles.Vessel;

import java.util.ArrayList;
import java.util.List;

public class OceanRace {

    List<Vessel> vessels = new ArrayList<>();

    public OceanRace(){

    }

    public void registerRacer(Vessel vessel){
        vessels.add(vessel);
    }

    public void simulateRace(){
        for(Vessel vessel : vessels){
            vessel.prepareForLap();
            vessel.moveForADay();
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
