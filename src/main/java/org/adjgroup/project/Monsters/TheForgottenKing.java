package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class TheForgottenKing extends MonsterRegular {
    private final int ID = 11; // Incrementing the ID

    public TheForgottenKing() {
        this.setName("The Forgotten King");
        this.setHealthBoost(97); // Example health boost - suggests a powerful, albeit forgotten, foe
        this.setGoldDropBoost(65); // Example gold drop boost - perhaps he carries valuable relics
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID11); // Assuming you have an ID11 animation
    }

    public TheForgottenKing(double healthBoost, double goldBoost) {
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
        return "TheForgottenKing" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}