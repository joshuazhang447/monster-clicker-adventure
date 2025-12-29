package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Moonshade extends MonsterRegular {
    private final int ID = 15; // Incrementing the ID

    public Moonshade() {
        this.setName("Moonshade");
        this.setHealthBoost(191); // Example health boost - fitting for a spectral, moon-themed entity
        this.setGoldDropBoost(122); // Example gold drop boost
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID15); // Assuming you have an ID15 animation
    }

    public Moonshade(double healthBoost, double goldBoost) {
        setHealthBoost(healthBoost);
        setGoldDropBoost(goldBoost);
        setHP(9 + healthBoost);
        setGoldDrop(goldBoost + goldBoost);
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Moonshade" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}