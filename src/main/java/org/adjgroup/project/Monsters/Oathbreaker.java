package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Oathbreaker extends MonsterRegular {
    private final int ID = 37; // Incrementing the ID

    public Oathbreaker() {
        this.setName("Oathbreaker");
        this.setHealthBoost(303); // Example health boost - "Oathbreaker" suggests a powerful warrior with a tragic past, strong enough to break their oath.
        this.setGoldDropBoost(187); // Example gold drop boost - A powerful and difficult foe should yield a good reward.
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID37); // Assuming you have an ID37 animation
    }

    public Oathbreaker(double healthBoost, double goldBoost) {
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
        return "Oathbreaker" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}