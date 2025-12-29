package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Effulgent extends MonsterRegular {
    private final int ID = 18; // Incrementing the ID

    public Effulgent() {
        this.setName("Effulgent");
        this.setHealthBoost(56); // Example health boost - Effulgent suggests a powerful, radiant being
        this.setGoldDropBoost(30); // Example gold drop boost
        this.setHP(20 + getHealthBoost()); // Minimum health is now 20
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID18); // Assuming you have an ID18 animation
    }

    public Effulgent(double healthBoost, double goldBoost) {
        setHealthBoost(healthBoost);
        setGoldDropBoost(goldBoost);
        setHP(20 + healthBoost); // Minimum health is now 20
        setGoldDrop(goldBoost + goldBoost);
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Effulgent" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}