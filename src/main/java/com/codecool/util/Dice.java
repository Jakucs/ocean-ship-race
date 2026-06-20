package com.codecool.util;

import java.util.Random;

public class Dice {
    static Random random = new Random();
    private static String[] shipNames = {
            "Unrivalled",
            "Springbank",
            "The Keats",
            "Vanneau",
            "Clown",
            "Bideford",
            "Cambridge",
            "Griper",
            "The Cracker",
            "Tally-Ho",
            "The Airedale",
            "Busy",
            "Repulse",
            "Polperro",
            "Pelican Prize",
            "Felicity",
            "Earl of Peterborough",
            "The Alexander",
            "Grass Snake",
            "Elfin"
    };
    public static String randomName() {
        return shipNames[random.nextInt(0, shipNames.length)];
    }
}
