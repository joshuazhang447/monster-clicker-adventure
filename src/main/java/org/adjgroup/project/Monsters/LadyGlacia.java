package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class LadyGlacia extends MonsterRegular {
    private final int ID = 13; // Incrementing the ID

    public LadyGlacia() {
        this.setName("Lady Glacia");
        this.setHealthBoost(5); //9-11 Health
        this.setGoldDropBoost(8); //3-5 Gold
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID13); // Assuming you have an ID13 animation
    }

    public LadyGlacia(double healthBoost, double goldBoost) {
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
        return "LadyGlacia" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}