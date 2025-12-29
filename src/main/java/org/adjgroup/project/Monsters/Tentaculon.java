package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Tentaculon extends MonsterRegular {
    private final int ID = 25; // Incrementing the ID

    public Tentaculon() {
        this.setName("Tentaculon");
        this.setHealthBoost(33); // Example health boost - Tentaculon may be strange, so maybe not too tough
        this.setGoldDropBoost(28); // Example gold drop boost
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID25); // Assuming you have an ID25 animation
    }

    public Tentaculon(double healthBoost, double goldBoost) {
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
        return "Tentaculon" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}