package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Nova extends MonsterRegular {
    private final int ID = 45;

    public Nova() {
        this.setName("Nova");
        this.setHealthBoost(38); // Example health boost - This suggests a blend of power and elegance
        this.setGoldDropBoost(33); // Example gold drop boost - Should prove a rewarding foe
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID45); // Assuming you have an ID45 animation
    }

    public Nova(double healthBoost, double goldBoost) {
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
        return "Nova" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}