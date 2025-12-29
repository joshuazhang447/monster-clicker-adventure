package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class DreadknightMorvain extends MonsterRegular {
    private final int ID = 4; // Assuming you want to increment the ID

    public DreadknightMorvain() {
        this.setName("Dreadknight Morvain");
        this.setHealthBoost(191); // Higher health boost for a stronger monster
        this.setGoldDropBoost(122); // Higher gold drop boost
        this.setHP(getHP() + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID4); // Assuming you have an ID4 animation
    }

    public DreadknightMorvain(double healthBoost, double goldBoost) {
        setHealthBoost(healthBoost);
        setGoldDropBoost(goldBoost);
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Dreadknight Morvain" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}