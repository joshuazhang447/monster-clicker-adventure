package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Cryos extends MonsterRegular {
    private final int ID = 19; // Incrementing the ID

    public Cryos() {
        this.setName("Cryos");
        this.setHealthBoost(38); // Example health boost - "Cryos" suggests a powerful ice entity
        this.setGoldDropBoost(25); // Example gold drop boost
        this.setHP(20 + getHealthBoost()); // Minimum health is 20
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID19); // Assuming you have an ID19 animation
    }

    public Cryos(double healthBoost, double goldBoost) {
        setHealthBoost(healthBoost);
        setGoldDropBoost(goldBoost);
        this.setHP(20 + healthBoost);
        setGoldDrop(goldBoost + goldBoost);
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Cryos" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}