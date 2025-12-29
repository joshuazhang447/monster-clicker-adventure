package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Deathflare extends MonsterRegular {
    private final int ID = 23; // Incrementing the ID

    public Deathflare() {
        this.setName("Deathflare");
        this.setHealthBoost(223); // Example health boost - "Deathflare" suggests high lethality and resistance
        this.setGoldDropBoost(150); // Example gold drop boost - a great reward for taking down this dangerous foe
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID23); // Assuming you have an ID23 animation
    }

    public Deathflare(double healthBoost, double goldBoost) {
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
        return "Deathflare" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}