package org.adjgroup.project.Monsters;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.adjgroup.project.Animations.AnimationLibrary;

public class Werewolf extends MonsterRegular {
    private final int ID = 1; //This defines the monster ID, this is linked to the image

    //Option 1 constructor, hard code health boost and gold drop boost, updates the total HP and gold drop
    public Werewolf() {
        this.setName("Werewolf");
        this.setHealthBoost(3);
        this.setGoldDropBoost(2);
        this.setHP(getHP()+getHealthBoost());
        this.setGoldDrop(getBaseGoldDrop()+getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID1);
    }

    //Option 2 Constructor, could randomize the health
    public Werewolf(double healthBoost, double goldBoost) {
        this.setName("Werewolf");
        this.setHealthBoost(healthBoost);
        this.setGoldDropBoost(goldBoost);
        this.setHP(getHP()+getHealthBoost());
        this.setGoldDrop(getGoldDropBoost()+getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID1);
    }

    //Get the ID for sprite
    public int getID() {
        return ID;
    }


    //Info dump for debugging
    @Override
    public String toString() {
        return "Werewolf" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";

    }

    //This is death animation, call it when the monster is dead pls
}
