package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Nethermancer extends MonsterRegular {
    private final int ID = 33; // Incrementing the ID

    public Nethermancer() {
        this.setName("Nethermancer");
        this.setHealthBoost(38); // Example health boost - As a powerful magic user, Nethermancer should have substantial health
        this.setGoldDropBoost(33); // Example gold drop boost - Defeating it should be very rewarding
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID33); // Assuming you have an ID33 animation
    }

    public Nethermancer(double healthBoost, double goldBoost) {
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
        return "Nethermancer" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}