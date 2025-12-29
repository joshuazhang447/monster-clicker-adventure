package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Abyssalus extends MonsterRegular {
    private final int ID = 46;

    public Abyssalus() {
        this.setName("Abyssalus");
        this.setHealthBoost(42); // Example health boost - "Abyssalus" implies substantial power and otherworldly resilience
        this.setGoldDropBoost(37); // Example gold drop boost
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID46); // Assuming you have an ID46 animation
    }

    public Abyssalus(double healthBoost, double goldBoost) {
        setHealthBoost(healthBoost);
        setGoldDropBoost(goldBoost);
        this.setHP(30 + healthBoost);
        setGoldDrop(goldBoost + goldBoost);
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Abyssalus" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}