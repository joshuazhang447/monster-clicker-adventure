package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Skywrath extends MonsterRegular {
    private final int ID = 36; // Incrementing the ID

    public Skywrath() {
        this.setName("Skywrath");
        this.setHealthBoost(166); // Example health boost - Skywrath suggests a powerful flying foe with a wrathful nature
        this.setGoldDropBoost(99); // Example gold drop boost
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID36); // Assuming you have an ID36 animation
    }

    public Skywrath(double healthBoost, double goldBoost) {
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
        return "Skywrath" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}