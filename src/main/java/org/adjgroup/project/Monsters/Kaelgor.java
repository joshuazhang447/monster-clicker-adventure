package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Kaelgor extends MonsterRegular {
    private final int ID = 5;

    public Kaelgor() {
        this.setName("Kaelgor");
        this.setHealthBoost(23); //18-20 Health
        this.setGoldDropBoost(20); //13-15 Gold
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID5); // Assuming you have an ID5 animation for Kaelgor
    }

    public Kaelgor(double healthBoost, double goldBoost) {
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
        return "Kaelgor" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}