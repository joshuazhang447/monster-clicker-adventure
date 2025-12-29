package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class WailingBride extends MonsterRegular {
    private final int ID = 17; // Incrementing the ID

    public WailingBride() {
        this.setName("Wailing Bride");
        this.setHealthBoost(52); // Example health boost - often ghostly figures are not physically robust
        this.setGoldDropBoost(29); // Example gold drop boost
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID17); // Assuming you have an ID17 animation
    }

    public WailingBride(double healthBoost, double goldBoost) {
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
        return "Wailing Bride" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}