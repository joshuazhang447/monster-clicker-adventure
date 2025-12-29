package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class IroncladVarnis extends MonsterRegular {
    private final int ID = 3;

    public IroncladVarnis() {
        this.setName("Ironclad Varnis");
        this.setHealthBoost(20); //16-18 Health
        this.setGoldDropBoost(17); //10-12 Gold
        this.setHP(getHP()+getHealthBoost());
        this.setGoldDrop(getGoldDropBoost()+getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID3);
    }

    public IroncladVarnis(double healthBoost, double goldBoost) {
        setHealthBoost(healthBoost);
        setGoldDropBoost(goldBoost);
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Bunny" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}