package org.adjgroup.project.Monsters;


import javafx.scene.image.ImageView;
import org.adjgroup.project.Animations.AnimationLibrary;


public abstract class MonsterRegular {
    private double baseHP = 5; //Define Base HP of all monsters
    private double baseGoldDrop = 1; //Define the base drop gold of all monster
    private boolean killed = false; //All monster are alive when called
    private double healthBoost = 0; //Each monster has a healthBoost by itself
    private double goldDropBoost = 0; //Each monster has a gold boost
    private double HP = baseHP + healthBoost; //This is the monster's total HP
    private double GoldDrop = baseGoldDrop + goldDropBoost; // This is the monster's total gold drop
    private PlayerClass playerClass;
    private ImageView animation;
    private String name;
    AnimationLibrary animationLibrary = new AnimationLibrary(); // Create instance of AnimationLibrary


    //No-arg constructor
    public MonsterRegular() {
    }

    //Constructor for the base monster, should never be used(only for testing purposes)
    public MonsterRegular(double baseHP, double baseGoldDrop, boolean killed, PlayerClass playerClass) {
        this.baseHP = baseHP;
        this.baseGoldDrop = baseGoldDrop;
        this.killed = killed;
        this.playerClass = playerClass;
    }


    /**
     * This function when called deducts the damage,
     *
     * @param damage (the amount of damage monster has taken)
     */
    public void takeDamage(double damage) {
        double currentHP = getHP(); // Cache for getHP()
        double newHP = currentHP - damage;
        setHP(newHP);
        if (newHP <= 0) {
            setKilled(true);
            setHP(0);
        }
    }


    //Getters and setters


    public PlayerClass getPlayerClass() {
        return playerClass;
    }

    public double getBaseHP() {
        return baseHP;
    }

    public void setBaseHP(double baseHP) {
        this.baseHP = baseHP;
    }

    public double getBaseGoldDrop() {
        return baseGoldDrop;
    }

    public void setBaseGoldDrop(double baseGoldDrop) {
        this.baseGoldDrop = baseGoldDrop;
    }

    public boolean isKilled() {
        return killed;
    }

    public void setKilled(boolean killed) {
        this.killed = killed;
    }

    public double getHealthBoost() {
        return healthBoost;
    }

    public void setHealthBoost(double healthBoost) {
        this.healthBoost = healthBoost;
//        setHP(baseHP + healthBoost);
    }

    public double getGoldDropBoost() {
        return goldDropBoost;
    }

    public void setGoldDropBoost(double goldDropBoost) {
        this.goldDropBoost = goldDropBoost;
    }

    public double getHP() {
        return HP;
    }

    public void setHP(double HP) {
        this.HP = HP;
    }

    public double getGoldDrop() {
        return GoldDrop;
    }

    public void setGoldDrop(double goldDrop) {
        GoldDrop = goldDrop;
    }


    public ImageView getAnimation() {
        return animation;
    }

    public void setAnimation(ImageView animation) {
        this.animation = animation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //Debug info dump
    @Override
    public String toString() {
        return "monsterRegular{" +
                "baseHP=" + baseHP +
                ", baseGoldDrop=" + baseGoldDrop +
                ", killed=" + killed +
                '}';
    }

    public ImageView died() {
        ImageView deathImage = animationLibrary.death;
        return deathImage; // Return the death animation ImageView
    }
}