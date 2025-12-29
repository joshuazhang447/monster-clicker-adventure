package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Bloodtusk extends MonsterRegular {
    private final int ID = 38; // Incrementing the ID

    public Bloodtusk() {
        this.setName("Bloodtusk");
        this.setHealthBoost(40); // Example health boost - "Bloodtusk" suggests a strong and brutal enemy
        this.setGoldDropBoost(35); // Example gold drop boost - High risk, High Reward.
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID38); // Assuming you have an ID38 animation
    }

    public Bloodtusk(double healthBoost, double goldBoost) {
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
        return "Bloodtusk" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}