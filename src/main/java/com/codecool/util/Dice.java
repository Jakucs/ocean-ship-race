package com.codecool.util;

import java.util.Random;

public class Dice {
    static Random random = new Random();
    static boolean isOilSick;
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

    public static int randomSpeed() {
        return random.nextInt(80, 111);
    }

    public static void randomOilSick(){
        isOilSick = random.nextInt(0, 11) <4;
    }

    public static boolean getIsOilSick() {
        return isOilSick;
    }

    public static String generateRandomNumber() {
        return Integer.toString(random.nextInt(1, 1001));
    }

    public static boolean isStormy(int chance){
        return random.nextInt(1, 101) < 30;
    }

    public static int randomSlow() {
        return random.nextInt(5, 51);
    }

    public static boolean randomBreakDown() {
        return random.nextInt(0, 6) < 100;
    }
}
